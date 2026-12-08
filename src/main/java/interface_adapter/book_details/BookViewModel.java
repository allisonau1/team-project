package interface_adapter.book_details;

import java.util.ArrayList;
import java.util.List;

/**
 * The view model for the Book Details view.
 */
public class BookViewModel {
    private final List<BookViewModelListener> listeners = new ArrayList<>();
    /** The name used to switch to this view. */
    public static final String VIEW_NAME = "Book";

    private BookViewState state = new BookViewState();

    /**
     * Returns the state.
     * @return the state
     */
    public BookViewState getState() {
        return this.state;
    }

    /**
     * Sets the state.
     * @param state the state
     */
    public void setState(BookViewState state) {
        this.state = state;
    }

    /**
     * Adds a listener to be told when state changes
     * @param listener the listener to add
     */
    public void addListener(BookViewModelListener listener) {
        listeners.add(listener);
    }

    /**
     * Tells every added listener state has changed
     */
    public void notifyStateChanged() {
        for (BookViewModelListener listener : listeners) {
            listener.bookChanged();
        }
    }

    /**
     * Shows a search result in the Book Details view.
     * @param openLibraryID the Open Library ID of the book
     * @param title the title of the book
     * @param author the author of the book
     * @param isbn the ISBN of the book
     * @param publicationYear the first publication year
     * @param coverID the Open Library cover ID
     */
    public void setSelectedBook(
            String openLibraryID,
            String title,
            String author,
            String isbn,
            Integer publicationYear,
            Integer coverID) {

        state.setOpenLibraryID(openLibraryID);
        state.setTitle(title);
        state.setAuthor(author);
        state.setIsbn(isbn);
        state.setPublicationYear(publicationYear);
        state.setCoverId(coverID);

        notifyStateChanged();
    }
}