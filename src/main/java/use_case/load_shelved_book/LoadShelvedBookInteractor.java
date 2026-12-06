package use_case.load_shelved_book;

import entity.Book;
import entity.Review;

/**
 * Loads a book from the user's bookshelf.
 * Looks the book up by its Open Library ID and passes its details to the presenter.
 */
public class LoadShelvedBookInteractor implements LoadShelvedBookInputBoundary {
    private final LoadShelvedBookDataAccessInterface bookshelfDataAccessObject;
    private final LoadShelvedBookOutputBoundary loadShelvedBookPresenter;

    /**
     * Constructs a LoadShelvedBookInteractor.
     * @param bookshelfDataAccessObject provides access to the bookshelf
     * @param loadShelvedBookPresenter prepares the output for the user
     */
    public LoadShelvedBookInteractor(LoadShelvedBookDataAccessInterface bookshelfDataAccessObject,
                                     LoadShelvedBookOutputBoundary loadShelvedBookPresenter) {
        this.bookshelfDataAccessObject = bookshelfDataAccessObject;
        this.loadShelvedBookPresenter = loadShelvedBookPresenter;
    }

    /**
     * Looks up the selected book and reports its details.
     * @param inputData contains the Open Library ID of the book to load
     */
    @Override
    public void execute(LoadShelvedBookInputData inputData) {
        final Book book = bookshelfDataAccessObject.getBook(inputData.getOpenLibraryId());

        if (book == null) {
            loadShelvedBookPresenter.prepareFailView("This book is not on your bookshelf.");
            return;
        }

        // Turn the entity into plain data before it leaves the use case
        final Review review = book.getReview();
        final Integer rating = review == null ? null : review.getRating();
        final String reviewText = review == null || review.getReviewText() == null
                ? "" : review.getReviewText();

        loadShelvedBookPresenter.prepareSuccessView(new LoadShelvedBookOutputData(
                book.getOpenLibraryId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublicationYear(),
                book.getDateAdded(),
                book.getCoverID(),
                rating,
                reviewText));
    }
}