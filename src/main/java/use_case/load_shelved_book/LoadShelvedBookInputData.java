package use_case.load_shelved_book;

/**
 * Stores the input data required to load a book from the user's bookshelf.
 */
public class LoadShelvedBookInputData {
    private final String openLibraryId;

    /**
     * Creates a LoadShelvedBookInputData object.
     * @param openLibraryId the Open Library ID of the book to load
     */
    public LoadShelvedBookInputData(String openLibraryId) {
        this.openLibraryId = openLibraryId;
    }

    /**
     * Returns the Open Library ID of the book to load.
     * @return the Open Library ID
     */
    public String getOpenLibraryId() {
        return openLibraryId;
    }
}
