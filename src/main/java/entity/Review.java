package entity;


/**
 * A user's rating and/or written review of a book.
 */
public class Review{
    /** The lowest allowed rating. */
    public static final int MIN_RATING = 0;
    /** The highest allowed rating. */
    public static final int MAX_RATING = 5;

    private final String openLibraryID;
    private final Integer rating;
    private final String review;

    /**
     * Creates a review.
     * @param openLibraryID the Open Library ID of the reviewed book
     * @param rating the rating from MIN_RATING to MAX_RATING, or null for no rating
     * @param review the review text, or null for no text
     * @throws IllegalArgumentException if the rating is out of range
     */
    public Review(String openLibraryID, Integer rating, String review){
        if (rating != null && (rating>MAX_RATING || rating< MIN_RATING)){
            throw new IllegalArgumentException("Rating must be between "
                    + MIN_RATING + " - " + MAX_RATING);
        }
        this.openLibraryID = openLibraryID;
        this.rating = rating;
        this.review = review == null ? "" : review;
    }

    /**
     * Returns the rating.
     * @return the rating
     */
    public Integer getRating(){
        return rating;
    }
    /**
     * Returns the review.
     * @return the review
     */
    public String getReview(){
        return review;
    }
}
