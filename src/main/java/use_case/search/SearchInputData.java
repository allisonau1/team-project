package use_case.search;

/**
 * The Input Data for the Search Use Case.
 */
public class SearchInputData {
    private final String query;

    /**
     * Creates the input data.
     * @param query the text to search for
     */
    public SearchInputData(String query) {
        this.query = query;
    }

    /**
     * Returns the query.
     * @return the query
     */
    public String getQuery(){
        return this.query;
    }
}
