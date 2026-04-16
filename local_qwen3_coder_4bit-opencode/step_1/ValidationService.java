import java.util.Map;
import java.util.Objects;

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
        
        // Validate that price and quantity are numeric
        Object priceObj = item.get("price");
        Object quantityObj = item.get("quantity");
        
        if (priceObj == null || quantityObj == null) {
            return false;
        }
        
        // Validate that price and quantity can be parsed as numbers
        try {
            if (!(priceObj instanceof Number) && !(priceObj instanceof String)) {
                return false;
            }
            
            if (!(quantityObj instanceof Number) && !(quantityObj instanceof String)) {
                return false;
            }
            
            // Try to parse as numbers
            if (priceObj instanceof String) {
                Double.parseDouble((String) priceObj);
            } else if (priceObj instanceof Number) {
                ((Number) priceObj).doubleValue();
            }
            
            if (quantityObj instanceof String) {
                Integer.parseInt((String) quantityObj);
            } else if (quantityObj instanceof Number) {
                ((Number) quantityObj).intValue();
            }
        } catch (NumberFormatException e) {
            return false;
        }
        
        return true;
    }
}