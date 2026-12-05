package use_case.load_shelved_book;

import java.time.LocalDateTime;

/**
 * Stores the details of a loaded shelved book as plain data for the presenter.
 */
public class LoadShelvedBookOutputData {
    private final String openLibraryId;
    private final String title;
    private final String author;
    private final String isbn;
    private final Integer publicationYear;
    private final LocalDateTime dateAdded;
    private final Integer coverId;
    private final Integer rating;
    private final String reviewText;

    /**
     * Creates a LoadShelvedBookOutputData object.
     * @param openLibraryId the Open Library ID of the book
     * @param title the title of the book
     * @param author the author of the book, may be null
     * @param isbn the ISBN of the book, may be null
     * @param publicationYear the first publication year, may be null
     * @param dateAdded when the book was added to the bookshelf, may be null
     * @param coverId the Open Library cover ID, may be null
     * @param rating the user's rating, or null if not rated
     * @param reviewText the user's review, or an empty string if not reviewed
     */
    public LoadShelvedBookOutputData(String openLibraryId, String title, String author,
                                     String isbn, Integer publicationYear,
                                     LocalDateTime dateAdded, Integer coverId,
                                     Integer rating, String reviewText) {
        this.openLibraryId = openLibraryId;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.dateAdded = dateAdded;
        this.coverId = coverId;
        this.rating = rating;
        this.reviewText = reviewText;
    }

    public String getOpenLibraryId() {
        return openLibraryId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public LocalDateTime getDateAdded() {
        return dateAdded;
    }

    public Integer getCoverId() {
        return coverId;
    }

    public Integer getRating() {
        return rating;
    }

    public String getReviewText() {
        return reviewText;
    }
}