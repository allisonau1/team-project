package interface_adapter.remove_book;

import java.util.ArrayList;
import java.util.List;

/**
 * The ViewModel for removing a book from the bookshelf.
 */
public class RemoveBookViewModel {
    private final List<RemoveBookViewModelListener> listeners = new ArrayList<>();

    private RemoveBookState state = new RemoveBookState();

    /**
     * Returns the state.
     * @return the state
     */
    public RemoveBookState getState() {
        return this.state;
    }

    /**
     * Sets the state.
     * @param state the state
     */
    public void setState(RemoveBookState state) {
        this.state = state;
    }

    /**
     * Adds a listener to be told when the state changes.
     * @param listener the listener to add
     */
    public void addListener(RemoveBookViewModelListener listener) {
        listeners.add(listener);
    }

    /**
     * Tells every listener that the state has changed.
     */
    public void notifyStateChanged() {
        for (RemoveBookViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }
}
