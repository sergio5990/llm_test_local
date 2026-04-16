import java.util.Map;
import java.util.HashMap;

/**
 * Service class for formatting results from data processing operations.
 */
public class ResultFormatter {
    
    /**
     * Formats a processed item with calculated total and category information.
     *
     * @param item The original data item
     * @param total The calculated total amount for the item
     * @return A formatted map containing name, total and category information
     */
    public Map<String, Object> formatResult(Map<String, Object> item, double total) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        Map<String, Object> processedItem = new HashMap<>();
        
        // Set the name or default to "Unnamed"
        Object nameObj = item.get("name");
        String name = (nameObj != null) ? nameObj.toString() : "Unnamed";
        processedItem.put("name", name);
        
        // Set the calculated total
        processedItem.put("total", total);
        
        // Determine category based on total amount
        String category = (total > 100) ? "expensive" : "cheap";
        processedItem.put("category", category);
        
        return processedItem;
    }
}