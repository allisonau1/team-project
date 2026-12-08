package interface_adapter.load_shelved_book;

import interface_adapter.shelved_book_details.ShelvedBookState;
import interface_adapter.shelved_book_details.ShelvedBookViewModel;
import use_case.load_shelved_book.LoadShelvedBookOutputBoundary;
import use_case.load_shelved_book.LoadShelvedBookOutputData;

import java.time.format.DateTimeFormatter;

/**
 * The presenter for the Load Shelved Book use case.
 * Fills the shelved book view model with the loaded book's details.
 */
public class LoadShelvedBookPresenter implements LoadShelvedBookOutputBoundary {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final String NOT_AVAILABLE = "N/A";

    private final ShelvedBookViewModel shelvedBookViewModel;

    /**
     * Creates the presenter.
     * @param shelvedBookViewModel the view model to update
     */
    public LoadShelvedBookPresenter(ShelvedBookViewModel shelvedBookViewModel) {
        this.shelvedBookViewModel = shelvedBookViewModel;
    }

    /**
     * Shows the loaded book's details, turning missing values into "N/A".
     * @param outputData the details of the loaded book
     */
    @Override
    public void prepareSuccessView(LoadShelvedBookOutputData outputData) {
        final ShelvedBookState state = shelvedBookViewModel.getState();
        state.setOpenLibraryID(outputData.getOpenLibraryId());
        state.setTitle(outputData.getTitle());
        state.setAuthor(orNotAvailable(outputData.getAuthor()));
        state.setIsbn(orNotAvailable(outputData.getIsbn()));
        state.setPublicationYear(outputData.getPublicationYear() == null
                ? NOT_AVAILABLE : String.valueOf(outputData.getPublicationYear()));
        state.setDateAdded(outputData.getDateAdded() == null
                ? NOT_AVAILABLE : outputData.getDateAdded().format(DATE_FORMAT));
        state.setCoverId(outputData.getCoverId());
        state.setRating(outputData.getRating());
        state.setReviewText(outputData.getReviewText());
        // Clear messages left over from the previously opened book
        state.setMessage("");
        state.setErrorMessage("");
        shelvedBookViewModel.setState(state);
        shelvedBookViewModel.notifyStateChanged();
    }

    /**
     * Shows an error message.
     * @param errorMessage the explanation of the failure
     */
    @Override
    public void prepareFailView(String errorMessage) {
        final ShelvedBookState state = shelvedBookViewModel.getState();
        state.setErrorMessage(errorMessage);
        shelvedBookViewModel.setState(state);
        shelvedBookViewModel.notifyStateChanged();
    }

    private static String orNotAvailable(String value) {
        return value == null ? NOT_AVAILABLE : value;
    }
}