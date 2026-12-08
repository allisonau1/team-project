package interface_adapter;

import java.util.ArrayList;
import java.util.List;

/**
 * Model for the View Manager. Its state is the name of the View which
 * is currently active. An initial state of "" is used.
 */
public class ViewManagerModel {

    private final List<ViewManagerModelListener> listeners = new ArrayList<>();

    private String currentViewName = "";

    /**
     * Returns the current view name.
     * @return the current view name
     */
    public String getCurrentViewName() {
        return this.currentViewName;
    }

    /**
     * Sets which view should be shown.
     * @param currentViewName the name of the view to show
     */
    public void setState(String currentViewName) {
        this.currentViewName = currentViewName;
    }

    /**
     * Adds a listener to be told when the current view changes.
     * @param listener the listener to add
     */
    public void addListener(ViewManagerModelListener listener) {
        listeners.add(listener);
    }

    /**
     * Tells every listener that the current view has changed.
     */
    public void notifyViewChanged() {
        for (ViewManagerModelListener listener : listeners) {
            listener.viewChanged();
        }
    }

}