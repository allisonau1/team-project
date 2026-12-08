package interface_adapter.add_book;

/**
 * The state for the Add Book view model: the result message and whether it succeeded.
 */
public class AddBookState {

    private String message = "";
    private boolean successful;

    /**
     * Returns the message.
     * @return the message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Sets the message.
     * @param message the message
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Returns whether the book was added successfully.
     * @return true if the book was added
     */
    public boolean isSuccessful() {
        return successful;
    }

    /**
     * Sets whether the book was added successfully.
     * @param successful true if the book was added
     */
    public void setSuccessful(boolean successful) {
        this.successful = successful;
    }
}