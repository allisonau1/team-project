package interface_adapter.search;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * The state for the Search View Model.
 */
public class SearchState {
    private String resultError;
    private List<String> titles = new ArrayList<>();
    private List<String> authors = new ArrayList<>();
    private List<Integer> coverIds = new ArrayList<>();
    private List<String> openLibraryIds = new ArrayList<>();
    private List<String> isbns = new ArrayList<>();
    private List<Integer> publicationYears = new ArrayList<>();

    /**
     * Returns the result error.
     * @return the result error
     */
    public String getResultError() {
        return resultError;
    }

    /**
     * Replaces the shown results with a new list of search results.
     * @param results one map of book details per result
     */
    public void setResult(List<Map<String, Object>> results) {
        titles.clear();
        authors.clear();
        coverIds.clear();
        openLibraryIds.clear();
        isbns.clear();
        publicationYears.clear();
        for (Map<String, Object> result : results) {
            titles.add((String) result.get("title"));
            authors.add((String) result.get("author"));
            coverIds.add((Integer) result.get("coverID"));
            openLibraryIds.add((String) result.get("openLibraryId"));
            isbns.add((String) result.get("isbn"));
            publicationYears.add((Integer) result.get("publicationYear"));
        }

        this.titles = new ArrayList<>(titles);
        this.authors = new ArrayList<>(authors);
        this.coverIds = new ArrayList<>(coverIds);
        this.openLibraryIds = new ArrayList<>(openLibraryIds);
        this.isbns = new ArrayList<>(isbns);
        this.publicationYears = new ArrayList<>(publicationYears);
    }

    /**
     * Returns the titles.
     * @return the titles
     */
    public List<String> getTitles() {
        return titles;
    }

    /**
     * Returns the authors.
     * @return the authors
     */
    public List<String> getAuthors() {
        return authors;
    }

    /**
     * Returns the cover IDs.
     * @return the cover IDs
     */
    public List<Integer> getCoverIds() {
        return coverIds;
    }

    /**
     * Returns the Open Library IDs.
     * @return the Open Library IDs
     */
    public List<String> getOpenLibraryIds() {
        return openLibraryIds;
    }

    /**
     * Returns the ISBNs.
     * @return the ISBNs
     */
    public List<String> getIsbns() {
        return isbns;
    }

    /**
     * Returns the publication years.
     * @return the publication years
     */
    public List<Integer> getPublicationYears() {
        return publicationYears;
    }

    /**
     * Sets the result error.
     * @param resultError the result error
     */
    public void setResultError(String resultError) {
        this.resultError = resultError;
    }

    @Override
    public String toString() {
        return "SearchState{" +
                "titles=" + titles +
                ", authors=" + authors +
                ", coverIds=" + coverIds +
                ", openLibraryIds=" + openLibraryIds +
                ", resultError=" + resultError +
                '}';
    }
}
