import java.util.Map;

/**
 * Utility class for data calculations.
 * This class handles all mathematical operations and calculations
 * related to processing items in the system.
 */
public class DataCalculator {
    
    /**
     * Calculates the total price for an item after applying discount.
     * 
     * @param price The unit price of the item
     * @param quantity The quantity of items
     * @param discount The discount rate (0.0 to 1.0)
     * @return The calculated total price
     * @throws IllegalArgumentException if price or quantity is negative or discount is out of range
     */
    public static double calculateTotal(double price, int quantity, double discount) {
        if (price < 0 || quantity < 0) {
            throw new IllegalArgumentException("Price and quantity must be non-negative");
        }
        
        if (discount < 0 || discount > 1) {
            throw new IllegalArgumentException("Discount must be between 0 and 1");
        }
        
        return price * quantity * (1 - discount);
    }
    
    /**
     * Determines the category of an item based on its total price.
     * 
     * @param total The total price of the item
     * @return "expensive" if total > 100, otherwise "cheap"
     */
    public static String determineCategory(double total) {
        return total > 100 ? "expensive" : "cheap";
    }
    
    /**
     * Extracts a numeric value from a map with the specified key.
     * 
     * @param item The map containing item data
     * @param key The key to look for in the map
     * @return The numeric value associated with the key, or null if not found
     */
    public static Number extractNumber(Map<String, Object> item, String key) {
        if (item == null || key == null) {
            return null;
        }
        
        Object value = item.get(key);
        if (value instanceof Number) {
            return (Number) value;
        }
        
        return null;
    }
}