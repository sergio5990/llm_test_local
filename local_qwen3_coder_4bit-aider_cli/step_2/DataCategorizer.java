import java.util.Map;

/**
 * Service responsible for categorizing data items based on their total value.
 */
public class DataCategorizer {
    
    /**
     * Categorizes an item based on its total value.
     *
     * @param total The calculated total of the item
     * @return "expensive" if total > 100, "cheap" otherwise
     */
    public String categorize(double total) {
        return total > 100 ? "expensive" : "cheap";
    }
}
