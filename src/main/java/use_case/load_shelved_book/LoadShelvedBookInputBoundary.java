package use_case.load_shelved_book;

/**
 * Input Boundary for loading a book from the user's bookshelf.
 */
public interface LoadShelvedBookInputBoundary {
    /**
     * Executes the Load Shelved Book use case.
     * @param loadShelvedBookInputData the input data
     */
    void execute(LoadShelvedBookInputData loadShelvedBookInputData);
}
