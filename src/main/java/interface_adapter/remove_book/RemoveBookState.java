package interface_adapter.remove_book;

/**
 * The state for the Remove Book View Model.
 */
public class RemoveBookState {
    private String removedOpenLibraryId;
    private String message;
    private String error;

    /**
     * Returns the removed Open Library ID.
     * @return the removed Open Library ID
     */
    public String getRemovedOpenLibraryId() {
        return removedOpenLibraryId;
    }

    /**
     * Returns the message.
     * @return the message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Returns the error.
     * @return the error
     */
    public String getError() {
        return error;
    }

    /**
     * Sets the removed Open Library ID.
     * @param removedOpenLibraryId the removed Open Library ID
     */
    public void setRemovedOpenLibraryId(String removedOpenLibraryId) {
        this.removedOpenLibraryId = removedOpenLibraryId;
    }

    /**
     * Sets the message.
     * @param message the message
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Sets the error.
     * @param error the error
     */
    public void setError(String error) {
        this.error = error;
    }

    @Override
    public String toString() {
        return "RemoveBookState{"
                + "removedOpenLibraryId='" + removedOpenLibraryId + '\''
                + ", message='" + message + '\''
                + ", error='" + error + '\''
                + '}';
    }
}
