package use_case.search;

import data_access.InMemoryBookDataAccessObject;
import entity.Book;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static javax.swing.UIManager.put;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SearchInteractorTest {
    @Test
    void forwardsQueryToDaoAndResultToPresenter() {
        List<Map<String, Object>> expectedResult = List.of(
                new HashMap<String, Object>() {{
                    put("openLibraryId", "/works/OL82563W");
                    put("title", "Harry Potter and the Philosopher's Stone");
                    put("author", "J. K. Rowling");
                    put("publicationYear", 1997);
                    put("isbn", null);
                    put("coverID", 15155833);
                }},
                new HashMap<String, Object>() {{
                    put("openLibraryId", "/works/OL82537W");
                    put("title", "Harry Potter and the Chamber of Secrets");
                    put("author", "J. K. Rowling");
                    put("publicationYear", 1998);
                    put("isbn", null);
                    put("coverID", 15158664);
                }},
                new HashMap<String, Object>() {{
                    put("openLibraryId", "/works/OL82536W");
                    put("title", "Harry Potter and the Prisoner of Azkaban");
                    put("author", "J. K. Rowling");
                    put("publicationYear", 1999);
                    put("isbn", null);
                    put("coverID", 10580435);
                }},
                new HashMap<String, Object>() {{
                    put("openLibraryId", "/works/OL82586W");
                    put("title", "Harry Potter and the Deathly Hallows");
                    put("author", "J. K. Rowling");
                    put("publicationYear", 2007);
                    put("isbn", null);
                    put("coverID", 15158660);
                }},
                new HashMap<String, Object>() {{
                    put("openLibraryId", "/works/OL82560W");
                    put("title", "Harry Potter and the Goblet of Fire");
                    put("author", "J. K. Rowling");
                    put("publicationYear", 2000);
                    put("isbn", null);
                    put("coverID", 12059372);
                }},
                new HashMap<String, Object>() {{
                    put("openLibraryId", "/works/OL82548W");
                    put("title", "Harry Potter and the Order of the Phoenix");
                    put("author", "J. K. Rowling");
                    put("publicationYear", 2003);
                    put("isbn", null);
                    put("coverID", 15158666);
                }},
                new HashMap<String, Object>() {{
                    put("openLibraryId", "/works/OL82565W");
                    put("title", "Harry Potter and the Half-Blood Prince");
                    put("author", "J. K. Rowling");
                    put("publicationYear", 2005);
                    put("isbn", null);
                    put("coverID", 10716273);
                }},
                new HashMap<String, Object>() {{
                    put("openLibraryId", "/works/OL14981609W");
                    put("title", "Harry Potter (series) 1-7");
                    put("author", "J. K. Rowling");
                    put("publicationYear", 1999);
                    put("isbn", null);
                    put("coverID", 8457523);
                }},
                new HashMap<String, Object>() {{
                    put("openLibraryId", "/works/OL17360811W");
                    put("title", "Harry Potter and the Cursed Child");
                    put("author", "Jack Thorne");
                    put("publicationYear", 2001);
                    put("isbn", null);
                    put("coverID", 8763851);
                }},
                new HashMap<String, Object>() {{
                    put("openLibraryId", "/works/OL20874116W");
                    put("title", "Harry Potter poster annual 2008");
                    put("author", "Warner Bros. Entertainment Inc");
                    put("publicationYear", 2007);
                    put("isbn", null);
                    put("coverID", 10195373);
                }}
        );
        List<String> receivedQueries = new ArrayList<>();
        List<Map<String, Object>> presentedResults = new ArrayList<>();

        SearchDataAccessInterface fakeDao = query -> {
            receivedQueries.add(query);
            List<Book> books = new ArrayList<>();
            for (Map<String, Object> info : expectedResult) {
                books.add(new Book(
                        (String) info.get("openLibraryId"),
                        (String) info.get("title"),
                        (String) info.get("author"),
                        (Integer) info.get("publicationYear"),
                        (String) info.get("isbn"),
                        (Integer) info.get("coverID")
                ));
            }
            return books;
        };

        SearchOutputBoundary fakePresenter = new SearchOutputBoundary() {
            @Override
            public void prepareSuccessView(SearchOutputData searchOutputData) {
                presentedResults.addAll(searchOutputData.getResult());
            }
            @Override
            public void prepareFailView(String error) {
                throw new AssertionError("Expected search to succeed: " + error);
            }
        };

        InMemoryBookDataAccessObject fakeInMemoryDao = new InMemoryBookDataAccessObject();

        SearchInteractor interactor = new SearchInteractor(fakeDao, fakePresenter, fakeInMemoryDao);
        interactor.execute(new SearchInputData("Harry Potter"));

        assertEquals(List.of("Harry Potter"), receivedQueries);
        assertEquals(expectedResult, presentedResults);
    }

    @Test
    void showsFailureAndSkipsSavingWhenSearchReturnsNull() {
        SearchDataAccessInterface fakeDao = query -> null;
        List<String> errors = new ArrayList<>();

        SearchOutputBoundary fakePresenter = new SearchOutputBoundary() {
            @Override
            public void prepareSuccessView(SearchOutputData outputData) {
                throw new AssertionError("Expected search to fail");
            }

            @Override
            public void prepareFailView(String error) {
                errors.add(error);
            }
        };

        InMemoryBookDataAccessObject fakeInMemoryDao =
                new InMemoryBookDataAccessObject() {
                    @Override
                    public void saveSearchResults(List<Book> results) {
                        throw new AssertionError("Saving should be skipped after a failed search");
                    }
                };

        SearchInteractor interactor =
                new SearchInteractor(fakeDao, fakePresenter, fakeInMemoryDao);

        interactor.execute(new SearchInputData("Harry Potter"));

        assertEquals(
                List.of("Couldn't load search results. Please try again."),
                errors
        );
    }
}
