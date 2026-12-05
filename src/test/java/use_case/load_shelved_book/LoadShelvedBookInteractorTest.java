package use_case.load_shelved_book;

import entity.Book;
import entity.Review;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class LoadShelvedBookInteractorTest {
    private static final String DUNE_ID = "OL893415W";
    private static final String EMMA_ID = "OL66554W";

    // This class acts as our "presenter" for our test.
    // It records what data is passed into its method calls,
    // then the test makes assertions using this information.
    private static class OutputRecorder implements LoadShelvedBookOutputBoundary {
        LoadShelvedBookOutputData success;
        String failure;

        @Override
        public void prepareSuccessView(LoadShelvedBookOutputData data) {
            success = data;
        }

        @Override
        public void prepareFailView(String error) {
            failure = error;
        }
    }

    // This class acts as our bookshelf DAO for our test.
    // It keeps the shelved books in memory instead of a file.
    private static class InMemoryBookshelfDataAccessObject
            implements LoadShelvedBookDataAccessInterface {
        private final Map<String, Book> books = new HashMap<>();

        void save(Book book) {
            books.put(book.getOpenLibraryId(), book);
        }

        @Override
        public Book getBook(String openLibraryId) {
            return books.get(openLibraryId);
        }
    }

    private static Book shelvedBook(String id, String title, String author,
                                    Integer year, String isbn, Integer coverId) {
        final Book book = new Book(id, title, author, year, isbn, coverId);
        book.setShelved(true);
        book.setDateAdded(LocalDateTime.of(2026, 11, 25, 10, 30));
        return book;
    }

    @Test
    void loadsAllDetailsOfAReviewedBook() {
        final InMemoryBookshelfDataAccessObject dao = new InMemoryBookshelfDataAccessObject();
        final Book dune = shelvedBook(DUNE_ID, "Dune", "Frank Herbert",
                1965, "9780441172719", 12345);
        dune.setReview(new Review(DUNE_ID, 5, "A classic."));
        dao.save(dune);
        final OutputRecorder presenter = new OutputRecorder();

        new LoadShelvedBookInteractor(dao, presenter)
                .execute(new LoadShelvedBookInputData(DUNE_ID));

        assertNull(presenter.failure);
        final LoadShelvedBookOutputData out = presenter.success;
        assertNotNull(out);
        assertEquals(DUNE_ID, out.getOpenLibraryId());
        assertEquals("Dune", out.getTitle());
        assertEquals("Frank Herbert", out.getAuthor());
        assertEquals("9780441172719", out.getIsbn());
        assertEquals(1965, out.getPublicationYear());
        assertEquals(LocalDateTime.of(2026, 11, 25, 10, 30), out.getDateAdded());
        assertEquals(12345, out.getCoverId());
        assertEquals(5, out.getRating());
        assertEquals("A classic.", out.getReviewText());
    }

    @Test
    void unreviewedBookHasNoRatingAndEmptyReview() {
        final InMemoryBookshelfDataAccessObject dao = new InMemoryBookshelfDataAccessObject();
        dao.save(shelvedBook(EMMA_ID, "Emma", "Jane Austen", 1815, null, null));
        final OutputRecorder presenter = new OutputRecorder();

        new LoadShelvedBookInteractor(dao, presenter)
                .execute(new LoadShelvedBookInputData(EMMA_ID));

        assertNull(presenter.failure);
        final LoadShelvedBookOutputData out = presenter.success;
        assertNotNull(out);
        assertNull(out.getRating());
        assertEquals("", out.getReviewText());
        // Missing values are passed through as null; the presenter shows them as "N/A"
        assertNull(out.getIsbn());
        assertNull(out.getCoverId());
    }

    @Test
    void failsWhenBookIsNotOnTheBookshelf() {
        final InMemoryBookshelfDataAccessObject dao = new InMemoryBookshelfDataAccessObject();
        dao.save(shelvedBook(DUNE_ID, "Dune", "Frank Herbert", 1965, null, null));
        final OutputRecorder presenter = new OutputRecorder();

        new LoadShelvedBookInteractor(dao, presenter)
                .execute(new LoadShelvedBookInputData(EMMA_ID));

        assertNull(presenter.success);
        assertEquals("This book is not on your bookshelf.", presenter.failure);
    }
}