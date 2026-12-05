package interface_adapter.shelved_book_details;

import java.util.ArrayList;
import java.util.List;

/**
 * The view model for the Shelved Book view.
 */
public class ShelvedBookViewModel {
    private final List<ShelvedBookViewModelListener> listeners = new ArrayList<>();
    /** The name used to switch to this view. */
    public static final String VIEW_NAME = "ShelvedBook";

    private ShelvedBookState state = new ShelvedBookState();

    /**
     * Returns the state.
     * @return the state
     */
    public ShelvedBookState getState() {
        return this.state;
    }

    /**
     * Sets the state.
     * @param state the state
     */
    public void setState(ShelvedBookState state) {
        this.state = state;
    }

    /**
     * Adds a listener to be told when state changes
     * @param listener the listener to add
     */
    public void addListener(ShelvedBookViewModelListener listener){
        listeners.add(listener);
    }

    /**
     * Tells every added listener state has changed
     */
    public void notifyStateChanged() {
        for (ShelvedBookViewModelListener listener:listeners){
            listener.shelvedBookChanged();
        }
    }
}
