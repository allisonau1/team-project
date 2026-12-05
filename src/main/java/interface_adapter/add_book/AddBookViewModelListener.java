package interface_adapter.add_book;

/**
 * A listener that is told when the Add Book state changes.
 */
public interface AddBookViewModelListener {

    /**
     * Called when the add book result changes.
     */
    void addBookStateChanged();
}