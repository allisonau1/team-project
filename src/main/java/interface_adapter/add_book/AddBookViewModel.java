package interface_adapter.add_book;

import java.util.ArrayList;
import java.util.List;

/**
 * The view model for the Add Book use case.
 */
public class AddBookViewModel {

    private final List<AddBookViewModelListener> listeners = new ArrayList<>();

    private AddBookState state = new AddBookState();

    /**
     * Returns the state.
     * @return the state
     */
    public AddBookState getState() {
        return this.state;
    }

    /**
     * Sets the add book result and tells every listener.
     * @param message the message to show
     * @param successful true if the book was added
     */
    public void setResult(String message, boolean successful) {
        state.setMessage(message);
        state.setSuccessful(successful);
        notifyStateChanged();
    }

    /**
     * Adds a listener to be notified when the state changes.
     * @param listener the listener to add
     */
    public void addListener(AddBookViewModelListener listener) {
        listeners.add(listener);
    }

    /**
     * Notifies all listeners that the state has changed.
     */
    public void notifyStateChanged() {
        for (AddBookViewModelListener listener : listeners) {
            listener.addBookStateChanged();
        }
    }
}