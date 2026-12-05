package use_case.load_shelved_book;

/**
 * Output Boundary for the Load Shelved Book use case.
 */
public interface LoadShelvedBookOutputBoundary {
    /**
     * Prepares the success view with the details of the loaded book.
     * @param outputData the output data
     */
    void prepareSuccessView(LoadShelvedBookOutputData outputData);

    /**
     * Prepares the failure view for the Load Shelved Book use case.
     * @param errorMessage the explanation of the failure
     */
    void prepareFailView(String errorMessage);
}
