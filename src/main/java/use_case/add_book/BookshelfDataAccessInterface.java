package use_case.add_book;

import entity.Bookshelf;

/**
 * Data Access Interface to handle the retrieving and saving of a bookshelf
 */
public interface BookshelfDataAccessInterface {

    /**
     * Returns the user's bookshelf.
     * @return the bookshelf
     */
    Bookshelf getBookshelf();

    /**
     * Checks whether a book is already on the bookshelf.
     * @param openLibraryId the Open Library ID of the book
     * @return true if the book is on the bookshelf
     */
    boolean existsOnBookshelf(String openLibraryId);

    /**
     * Saves the bookshelf.
     * @param bookshelf the bookshelf to save
     */
    void saveBookshelf(Bookshelf bookshelf);
}