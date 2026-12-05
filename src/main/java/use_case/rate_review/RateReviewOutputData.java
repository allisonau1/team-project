package use_case.rate_review;

/**
 * Stores the output data produced after a rating and/or review
 * is successfully saved.
 */
public class RateReviewOutputData  {
    private final String openLibraryID;
    private final Integer rating;
    private final String review;

    /**
     * Creates the output data.
     * @param openLibraryID the Open Library ID of the book
     * @param rating the saved rating, or null if none
     * @param review the saved review text
     */
    public RateReviewOutputData(String openLibraryID, Integer rating, String review) {
        this.openLibraryID = openLibraryID;
        this.rating = rating;
        this.review = review;
    }

    /**
     * Returns the review of the book.
     *
     * @return the added review of the book
     */
    public String getReview() {
        return review;
    }

    /**
     * Returns the rating of the book.
     *
     * @return the added rating of the book
     */
    public Integer getRating() {
        return rating;
    }

    /**
     * Returns the openLibraryID of the book.
     *
     * @return the added openLibraryID of the book
     */
    public String getOpenLibraryID() {return openLibraryID;}
}
