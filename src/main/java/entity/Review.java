package entity;

/**
 * Represents a user's rating and written review of a book.
 * A review contains the book's Open Library ID,
 * an optional numerical rating, and written feedback.
 */
public class Review {

    /** The minimum allowed book rating. */
    public static final int MIN_RATING = 1;

    /** The maximum allowed book rating. */
    public static final int MAX_RATING = 5;

    private final String openLibraryID;
    private final Integer rating;
    private final String reviewText;

    /**
     * Creates a review for a book.
     *
     * @param openLibraryID the Open Library ID of the reviewed book
     * @param rating the numerical rating, between 1 and 5, or null
     * @param reviewText the written review, or null if no review is provided
     * @throws IllegalArgumentException if the rating is not between 1 and 5
     */
    public Review(String openLibraryID, Integer rating, String reviewText) {
        if (rating != null && (rating > MAX_RATING || rating < MIN_RATING)) {
            throw new IllegalArgumentException("Rating must be between "
                    + MIN_RATING + " - " + MAX_RATING);
        }

        this.openLibraryID = openLibraryID;
        this.rating = rating;
        this.reviewText = reviewText == null ? "" : reviewText;
    }

    /**
     * Returns the numerical rating of the review.
     *
     * @return the rating, or null if no rating was provided
     */
    public Integer getRating() {
        return rating;
    }

    /**
     * Returns the written review.
     *
     * @return the written review text
     */
    public String getReviewText() {
        return reviewText;
    }
}