package interface_adapter.load_shelved_book;

import use_case.load_shelved_book.LoadShelvedBookInputBoundary;
import use_case.load_shelved_book.LoadShelvedBookInputData;

/**
 * The controller for the Load Shelved Book use case.
 */
public class LoadShelvedBookController {
    private final LoadShelvedBookInputBoundary loadShelvedBookInteractor;

    public LoadShelvedBookController(LoadShelvedBookInputBoundary loadShelvedBookInteractor) {
        this.loadShelvedBookInteractor = loadShelvedBookInteractor;
    }

    /**
     * Executes the Load Shelved Book use case.
     * @param openLibraryId the Open Library ID of the book to load
     */
    public void execute(String openLibraryId) {
        final LoadShelvedBookInputData inputData = new LoadShelvedBookInputData(openLibraryId);
        loadShelvedBookInteractor.execute(inputData);
    }
}