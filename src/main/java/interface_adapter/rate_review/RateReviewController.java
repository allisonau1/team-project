package interface_adapter.rate_review;
import use_case.rate_review.RateReviewInputBoundary;
import use_case.rate_review.RateReviewInputData;

/**
 * Controller for the Rate Review Use Case
 */
public class RateReviewController {
    private final RateReviewInputBoundary rateReviewInteractor;

    /**
     * Creates the controller.
     * @param rateReviewInteractor the input boundary that runs the use case
     */
    public RateReviewController(RateReviewInputBoundary rateReviewInteractor){
        this.rateReviewInteractor = rateReviewInteractor;
    }

    /**
     * Executes the Rate Review Use Case
     * @param openLibraryID the Open Library ID of the book
     * @param rating the rating, or null for no rating
     * @param review the review text
     */
    public void execute (String openLibraryID, Integer rating, String review) {
        final RateReviewInputData rateReviewInputData =
                new RateReviewInputData(openLibraryID, rating, review);
        rateReviewInteractor.execute(rateReviewInputData);
        }

}

