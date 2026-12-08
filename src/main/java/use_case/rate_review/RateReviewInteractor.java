package use_case.rate_review;

import entity.Book;
import entity.Review;

/*
 * The rate and review interactor, the user may give a rating, review, or both.
 *
 */
public class RateReviewInteractor implements RateReviewInputBoundary{
    private final RateReviewDataAccessInterface dataAccessObject;
    private final RateReviewOutputBoundary rateReviewPresenter;
    /**
     * Constructs a RateReviewInteractor
     *
     * @param dataAccessObject provides access to book information
     * @param rateReviewOutputBoundary prepares the output for the user
     */
    public RateReviewInteractor(RateReviewDataAccessInterface dataAccessObject,
                                RateReviewOutputBoundary rateReviewOutputBoundary){
        this.dataAccessObject = dataAccessObject;
        this.rateReviewPresenter = rateReviewOutputBoundary;
    }

    /*
     * Saves the user's review and/or rating for a book on their bookshelf.
     *
     * Fails if the book does not exist or is not on the bookshelf,
     * or if a non-null rating falls outside MIN_RATING and MAX_RATING.
     * If both rating and trimmed review text are empty, any existing review on the book is
     * cleared and saved. Otherwise, a new Review replaces any existing review and is saved.
     *
     * @param rateReviewInputData the book's open library ID, rating, and review text
     */
    @Override
    public void execute(RateReviewInputData rateReviewInputData) {
        final String openLibraryID = rateReviewInputData.getOpenLibraryID();
        final Integer reviewRating = rateReviewInputData.getRating();
        final String reviewText = rateReviewInputData.getReview() == null ? "" :
                rateReviewInputData.getReview().trim();
        final Book book = dataAccessObject.getBook(openLibraryID);

        if (book == null|| !book.isShelved()){
            rateReviewPresenter.prepareFailView(openLibraryID
                    + " : Add book to bookshelf before reviewing it.");


        //checks if rating is valid
        } else if (reviewRating != null &&
                (reviewRating < Review.MIN_RATING || reviewRating > Review.MAX_RATING)){
            rateReviewPresenter.prepareFailView(openLibraryID
                    + " : Invalid rating, please enter number between "
                    + Review.MIN_RATING + " - " + Review.MAX_RATING );

        } else if (reviewRating == null && reviewText.isEmpty()) {
            // nothing entered: clear the book's review
            book.setReview(null);
            dataAccessObject.saveBookshelf(dataAccessObject.getBookshelf());
            rateReviewPresenter.prepareSuccessView(new RateReviewOutputData(book.getOpenLibraryId(),
                    null, ""));

        }else {
            // saves review to book
            final Review review = new Review(openLibraryID, reviewRating, reviewText);
            book.setReview(review);
            dataAccessObject.saveBookshelf(dataAccessObject.getBookshelf());
            rateReviewPresenter.prepareSuccessView(new RateReviewOutputData(book.getOpenLibraryId(),
                    review.getRating(), review.getReviewText()));

        }

    }

}
