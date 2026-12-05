package interface_adapter.book_details;

/**
 * A listener that is told when the selected book changes.
 */
public interface BookViewModelListener {
    /**
     * Called when a book state has changed. Listener
     * should read new state from view model and update what is displayed.
     */
    void bookChanged();
}
