import java.math.BigDecimal;
import java.util.Map;
import java.util.HashMap;

/**
 * Service class for formatting results from data processing operations.
 */
public class ResultFormatter {
    private static final BigDecimal DEFAULT_THRESHOLD = new BigDecimal("100");
    
    /**
     * Formats a processed item with calculated total and category information.
     *
     * @param item The original data item
     * @param total The calculated total amount for the item
     * @param options Processing options that may include threshold settings
     * @return A ProcessedItem record containing name, total and category information
     */
    public ProcessedItem formatResult(Map<String, Object> item, BigDecimal total, Map<String, Object> options) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        if (total == null) {
            throw new IllegalArgumentException("Total cannot be null");
        }
        
        // Determine category based on total amount
        BigDecimal threshold = getThreshold(options);
        Category category = (total.compareTo(threshold) > 0) ? Category.EXPENSIVE : Category.CHEAP;
        
        // Set the name or default to "Unnamed"
        Object nameObj = item.get("name");
        String name = (nameObj != null) ? nameObj.toString() : "Unnamed";
        
        return new ProcessedItem(name, total, category);
    }
    
    /**
     * Extracts the expensive threshold from options or returns default value.
     *
     * @param options The processing options map
     * @return BigDecimal threshold for expensive items
     */
    private BigDecimal getThreshold(Map<String, Object> options) {
        if (options != null && options.containsKey("expensiveThreshold")) {
            Object thresholdObj = options.get("expensiveThreshold");
            if (thresholdObj instanceof BigDecimal) {
                return (BigDecimal) thresholdObj;
            } else if (thresholdObj instanceof Number) {
                return new BigDecimal(thresholdObj.toString());
            } else if (thresholdObj instanceof String) {
                return new BigDecimal((String) thresholdObj);
            }
        }
        
        // Default value
        return DEFAULT_THRESHOLD;
    }
}