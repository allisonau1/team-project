package use_case.search;

import java.util.List;
import java.util.Map;

/**
 * The output data for the Search use case: one map of book details per result.
 */
public class SearchOutputData {
    private final List<Map<String, Object>> result;

    /**
     * Creates the output data.
     * @param result one map of book details per result
     */
    public SearchOutputData(List<Map<String, Object>> result) {
        this.result = result;
    }

    /**
     * Returns the result.
     * @return the result
     */
    public List<Map<String, Object>> getResult(){
        return this.result;
    }
}
