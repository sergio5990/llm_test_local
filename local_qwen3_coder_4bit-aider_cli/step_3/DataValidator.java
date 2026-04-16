import java.util.Map;
import java.util.logging.Logger;

/**
 * Service responsible for validating data items before processing.
 */
public class DataValidator {
    private static final Logger logger = Logger.getLogger(DataValidator.class.getName());

    /**
     * Validates if an item contains the required fields and valid data types.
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
        
        // Validate price and quantity types
        try {
            Object price = item.get("price");
            Object quantity = item.get("quantity");
            
            if (price == null || quantity == null) {
                return false;
            }
            
            // Check if they can be converted to numbers
            Double.parseDouble(price.toString());
            Integer.parseInt(quantity.toString());
            
        } catch (NumberFormatException e) {
            logger.warning("Invalid data types in item: " + item);
            return false;
        }
        
        return true;
    }
}
