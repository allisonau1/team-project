package interface_adapter;

/**
 * A listener that is told when the current view changes.
 */
public interface ViewManagerModelListener {

    /**
     * Update which view is currently being displayed.
     */
    void viewChanged();
}
