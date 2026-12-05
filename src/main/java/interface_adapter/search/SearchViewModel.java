package interface_adapter.search;

import java.util.ArrayList;
import java.util.List;

/**
 * The ViewModel for the Search View.
 */
public class SearchViewModel {
    private final List<SearchViewModelListener> listeners = new ArrayList<>();

    /** The name used to switch to this view. */
    public static final String VIEW_NAME = "Search";

    private SearchState state = new SearchState();

    /**
     * Returns the state.
     * @return the state
     */
    public SearchState getState() {
        return this.state;
    }

    /**
     * Sets the state.
     * @param state the state
     */
    public void setState(SearchState state) {
        this.state = state;
    }

    /**
     * Adds a listener to be told when the state changes.
     * @param listener the listener to add
     */
    public void addListener(SearchViewModelListener listener) {
        listeners.add(listener);
    }

    /**
     * Tells every listener that the state has changed.
     */
    public void notifyStateChanged() {
        for (SearchViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }
}
