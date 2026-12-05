package interface_adapter.add_book;
import use_case.add_book.AddBookInputBoundary;
import use_case.add_book.AddBookInputData;

/**
 * The controller for the Add Book use case.
 */
public class AddBookController {
     private final AddBookInputBoundary addBookInteractor;

     /**
      * Creates the controller.
      * @param addBookInteractor the input boundary that runs the use case
      */
     public AddBookController(AddBookInputBoundary addBookInteractor){
         this.addBookInteractor = addBookInteractor;
     }

    /**
     * Executes the Add Book Use Case.
     * @param openLibraryId the Open Library ID of the book to add
     */
    public void execute(String openLibraryId){
        final AddBookInputData addBookInputData = new AddBookInputData(openLibraryId);
        addBookInteractor.execute(addBookInputData);
    }


}
