package use_case.rate_review;
/**
 * The Input Data for the Rate and Review use case.
 */
public class RateReviewInputData {
    private final String openLibraryID;
    private final Integer rating;
    private final String review;

    /**
     * Creates the input data.
     * @param openLibraryID the Open Library ID of the book
     * @param rating the rating, or null for no rating
     * @param review the review text, or null for no text
     */
    public RateReviewInputData(String openLibraryID, Integer rating, String review) {
        this.openLibraryID = openLibraryID;
        this.rating = rating;
        this.review = review;
    }

    /**
     * Returns the review text of the selected book.
     *
     * @return the review text
     */
    public String getReview() {
        return review;
    }

    /**
     * Returns the rating of the selected book.
     *
     * @return the rating
     */
    public Integer getRating() {
        return rating;
    }

    /**
     * Returns the Open Library ID of the selected book.
     *
     * @return the Open Library ID
     */
    public String getOpenLibraryID() {return openLibraryID;}
}
