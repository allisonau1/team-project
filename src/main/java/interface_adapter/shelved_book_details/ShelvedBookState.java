package interface_adapter.shelved_book_details;

/**
 * The state information of the shelved book.
 * Stores the details of the selected book, including its title,
 * author, ISBN, publication year, date added, cover ID, rating,
 * and review text. Additionally, it stores status and error messages displayed in the view.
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
     * Returns the Open Library ID of the selected book.
     *
     * @return the Open Library ID
     */
    public String getOpenLibraryID() {
        return openLibraryID;
    }

    /**
     * Sets the Open Library ID of the selected book.
     *
     * @param openLibraryID the Open Library ID
     */
    public void setOpenLibraryID(String openLibraryID) {
        this.openLibraryID = openLibraryID;
    }

    /**
     * Returns the title of the selected book.
     *
     * @return the book title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the selected book.
     *
     * @param title the book title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Returns the author of the selected book.
     *
     * @return the book author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the selected book.
     *
     * @param author the book author
     */
    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Returns the ISBN of the selected book.
     *
     * @return the book ISBN
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Sets the ISBN of the selected book.
     *
     * @param isbn the book ISBN
     */
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    /**
     * Returns the publication year of the selected book.
     *
     * @return the publication year
     */
    public String getPublicationYear() {
        return publicationYear;
    }

    /**
     * Sets the publication year of the selected book.
     *
     * @param publicationYear the publication year
     */
    public void setPublicationYear(String publicationYear) {
        this.publicationYear = publicationYear;
    }

    /**
     * Returns the date the book was added to the bookshelf.
     *
     * @return the date added
     */
    public String getDateAdded() {
        return dateAdded;
    }

    /**
     * Sets the date the book was added to the bookshelf.
     *
     * @param dateAdded the date added
     */
    public void setDateAdded(String dateAdded) {
        this.dateAdded = dateAdded;
    }

    /**
     * Returns the cover ID of the selected book.
     *
     * @return the cover ID, or null if unavailable
     */
    public Integer getCoverId() {
        return coverId;
    }

    /**
     * Sets the cover ID of the selected book.
     *
     * @param coverId the cover ID
     */
    public void setCoverId(Integer coverId) {
        this.coverId = coverId;
    }

    /**
     * Returns the numerical rating of the selected book.
     *
     * @return the rating, or null if no rating was provided
     */
    public Integer getRating() {
        return rating;
    }

    /**
     * Sets the numerical rating of the selected book.
     *
     * @param rating the book rating
     */
    public void setRating(Integer rating) {
        this.rating = rating;
    }

    /**
     * Returns the written review of the selected book.
     *
     * @return the review text
     */
    public String getReviewText() {
        return reviewText;
    }

    /**
     * Sets the written review of the selected book.
     *
     * @param reviewText the review text
     */
    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    /**
     * Returns the status message displayed in the view.
     *
     * @return the status message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Sets the status message displayed in the view.
     *
     * @param message the status message
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Returns the error message displayed in the view.
     *
     * @return the error message
     */
    public String getErrorMessage() {
        return errorMessage;
    }

    /**
     * Sets the error message displayed in the view.
     *
     * @param errorMessage the error message
     */
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}