package use_case.sort_bookshelf;

import java.util.ArrayList;
import java.util.List;

import entity.Book;

/**
 * The interactor for the Sort Bookshelf use case.
 * Sorts a copy of the bookshelf so the stored order is never modified.
 */
public class SortBookshelfInteractor implements SortBookshelfInputBoundary {
    private final SortBookshelfDataAccessInterface dataAccess;
    private final SortBookshelfOutputBoundary presenter;

    /**
     * Creates the interactor.
     * @param dataAccess the data access object used to read the bookshelf
     * @param presenter the presenter that receives the sorted books
     */
    public SortBookshelfInteractor(SortBookshelfDataAccessInterface dataAccess,
                                   SortBookshelfOutputBoundary presenter) {
        this.dataAccess = dataAccess;
        this.presenter = presenter;
    }

    @Override
    public void execute(SortBookshelfInputData inputData) {
        // Copy so the stored order is never modified
        List<Book> books = new ArrayList<>(dataAccess.getBookshelf().getBooks());

        books.sort(inputData.getSortOption().getComparator());

        // Turn the entities into plain data before they leave the use case
        final List<String> openLibraryIds = new ArrayList<>();
        final List<String> titles = new ArrayList<>();
        final List<String> authors = new ArrayList<>();
        final List<Integer> coverIds = new ArrayList<>();
        final List<Integer> ratings = new ArrayList<>();
        for (Book book : books) {
            openLibraryIds.add(book.getOpenLibraryId());
            titles.add(book.getTitle());
            authors.add(book.getAuthor());
            coverIds.add(book.getCoverID());
            ratings.add(book.getReview() == null ? null : book.getReview().getRating());
        }

        presenter.prepareSuccessView(new SortBookshelfOutputData(
                openLibraryIds, titles, authors, coverIds, ratings, inputData.getSortOption()));
    }
}