import java.util.Map;

/**
 * Service class for validating data items before processing.
 */
public class ValidationService {
    
    /**
     * Validates that a data item contains required fields and valid data types.
     *
     * @param item The data item to validate
     * @return true if the item is valid, false otherwise
     */
    public boolean isValidItem(Map<String, Object> item) {
        if (item == null) {
            return false;
        }
        
        // Check for required fields
        if (!item.containsKey("price") || !item.containsKey("quantity")) {
            return false;
        }
        
        // Validate that price and quantity are numeric (redundant but keep for consistency)
        Object priceObj = item.get("price");
        Object quantityObj = item.get("quantity");
        
        if (priceObj == null || quantityObj == null) {
            return false;
        }
        
        // Basic type checks - validation of actual numeric values is done in calculation service
        return (priceObj instanceof Number || priceObj instanceof String) &&
               (quantityObj instanceof Number || quantityObj instanceof String);
    }
}