package interface_adapter.shelved_book_details;

/**
 * The state for the Shelved Book View. Which book is shown, its display details,
 * its rating and review, and any status or error message.
 * Holds only strings and numbers so that it does not depend on the Book entity.
 */
public class ShelvedBookState {
    private String openLibraryID = "";
    private String title = "";
    private String author = "";
    private String isbn = "N/A";
    private String publicationYear = "N/A";
    private String dateAdded = "N/A";
    private Integer coverId;
    private Integer rating;
    private String reviewText = "";
    private String message = "";
    private String errorMessage = "";

    /**
     * Returns the Open Library ID.
     * @return the Open Library ID
     */
    public String getOpenLibraryID() {
        return openLibraryID;
    }

    /**
     * Sets the Open Library ID.
     * @param openLibraryID the Open Library ID
     */
    public void setOpenLibraryID(String openLibraryID) {
        this.openLibraryID = openLibraryID;
    }

    /**
     * Returns the title.
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title.
     * @param title the title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Returns the author.
     * @return the author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author.
     * @param author the author
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Returns the ISBN.
     * @return the ISBN
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Sets the ISBN.
     * @param isbn the ISBN
     */
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    /**
     * Returns the publication year.
     * @return the publication year
     */
    public String getPublicationYear() {
        return publicationYear;
    }

    /**
     * Sets the publication year.
     * @param publicationYear the publication year
     */
    public void setPublicationYear(String publicationYear) {
        this.publicationYear = publicationYear;
    }

    /**
     * Returns the date added.
     * @return the date added
     */
    public String getDateAdded() {
        return dateAdded;
    }

    /**
     * Sets the date added.
     * @param dateAdded the date added
     */
    public void setDateAdded(String dateAdded) {
        this.dateAdded = dateAdded;
    }

    /**
     * Returns the cover ID.
     * @return the cover ID
     */
    public Integer getCoverId() {
        return coverId;
    }

    /**
     * Sets the cover ID.
     * @param coverId the cover ID
     */
    public void setCoverId(Integer coverId) {
        this.coverId = coverId;
    }

    /**
     * Returns the rating.
     * @return the rating
     */
    public Integer getRating() {
        return rating;
    }

    /**
     * Sets the rating.
     * @param rating the rating
     */
    public void setRating(Integer rating) {
        this.rating = rating;
    }

    /**
     * Returns the review text.
     * @return the review text
     */
    public String getReviewText() {
        return reviewText;
    }

    /**
     * Sets the review text.
     * @param reviewText the review text
     */
    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    /**
     * Returns the message.
     * @return the message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Sets the message.
     * @param message the message
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Returns the error message.
     * @return the error message
     */
    public String getErrorMessage() {
        return errorMessage;
    }

    /**
     * Sets the error message.
     * @param errorMessage the error message
     */
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}