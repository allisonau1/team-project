package app;

import javax.swing.*;
import java.io.IOException;

/**
 * Entry point of the application.
 */
public class Main {
    /**
     * Builds and shows the application window.
     * @param args unused
     * @throws IOException if the bookshelf file cannot be read
     */
    public static void main(String[] args) throws IOException {
        AppBuilder appBuilder = new AppBuilder();
        JFrame application = appBuilder
                .addBookshelfView()
                .addSearchView()
                .addShelvedBookView()
                .addBookDetailsView()
                .addAddBookUseCase()
                .addRemoveBookUseCase()
                .addSearchUseCase()
                .addRateReviewUseCase()
                .addLoadShelvedBookUseCase()
                .addSortBookshelfUseCase()
                .build();

        application.pack();
        application.setLocationRelativeTo(null);
        application.setVisible(true);
    }
}
