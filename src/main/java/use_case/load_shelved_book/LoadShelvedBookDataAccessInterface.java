package use_case.load_shelved_book;

import entity.Book;

/**
 * DAO interface for the Load Shelved Book use case.
 * Books are identified by their Open Library ID.
 */
public interface LoadShelvedBookDataAccessInterface {
    /**
     * Returns the book on the bookshelf with the given Open Library ID.
     * @param openLibraryId the Open Library ID of the book
     * @return the book, or null if it is not on the bookshelf
     */
    Book getBook(String openLibraryId);
}