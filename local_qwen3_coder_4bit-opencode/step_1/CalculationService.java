import java.util.Map;

/**
 * Service class for performing calculation operations on data items.
 */
public class CalculationService {
    
    /**
     * Calculates the total amount for a given item with optional discount.
     *
     * @param item The data item containing price and quantity information
     * @param options Processing options that may include discount settings
     * @return The calculated total amount
     * @throws IllegalArgumentException if item is null or contains invalid data types
     */
    public double calculateTotal(Map<String, Object> item, Map<String, Object> options) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        if (!item.containsKey("price") || !item.containsKey("quantity")) {
            throw new IllegalArgumentException("Item must contain price and quantity");
        }
        
        double price = getNumericValue(item.get("price"));
        int quantity = (int) getNumericValue(item.get("quantity"));
        
        double discount = 0.0;
        if (options != null && options.containsKey("discount")) {
            discount = getNumericValue(options.get("discount"));
        }
        
        return price * quantity * (1 - discount);
    }
    
    /**
     * Helper method to safely extract numeric values from objects.
     *
     * @param value The object containing a numeric value
     * @return The numeric value as a double
     * @throws IllegalArgumentException if the object is not convertible to number
     */
    private double getNumericValue(Object value) {
        if (value == null) {
            throw new IllegalArgumentException("Cannot extract numeric value from null");
        }
        
        if (value instanceof Number) {
            return ((Number) value).doubleValue();
        } else if (value instanceof String) {
            try {
                return Double.parseDouble((String) value);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Cannot parse string to numeric: " + value, e);
            }
        } else {
            throw new IllegalArgumentException("Cannot convert object to number: " + value);
        }
    }
}