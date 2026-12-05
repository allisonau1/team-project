package interface_adapter.book_details;

/**
 * The state for the Book Details view: the details of the selected search result.
 */
public class BookViewState {
    private String openLibraryID = "";
    private String title = "";
    private String author = "";
    private String isbn = "N/A";
    private Integer publicationYear;
    private String dateAdded = "N/A";
    private Integer coverId;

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
    public Integer getPublicationYear() {
        return publicationYear;
    }

    /**
     * Sets the publication year.
     * @param publicationYear the publication year
     */
    public void setPublicationYear(Integer publicationYear) {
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
    public Integer getCoverId() { return coverId;}

    /**
     * Sets the cover ID.
     * @param coverId the cover ID
     */
    public void setCoverId(Integer coverId) {
        this.coverId = coverId;
    }
}
