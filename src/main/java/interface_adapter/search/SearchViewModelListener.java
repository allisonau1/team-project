package interface_adapter.search;

/**
 * A listener that is told when the search state changes.
 */
public interface SearchViewModelListener {

    /**
     * The search state was updated.
     */
    void stateChanged();

}
