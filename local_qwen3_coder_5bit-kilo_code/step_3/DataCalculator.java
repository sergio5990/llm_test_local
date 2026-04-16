import java.math.BigDecimal;
import java.math.RoundingMode;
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
    public BigDecimal calculateTotal(BigDecimal price, int quantity, BigDecimal discount) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0 || quantity < 0) {
            throw new IllegalArgumentException("Price and quantity must be non-negative");
        }
        
        if (discount == null || discount.compareTo(BigDecimal.ZERO) < 0 || discount.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("Discount must be between 0 and 1");
        }
        
        BigDecimal quantityBD = BigDecimal.valueOf(quantity);
        BigDecimal result = price.multiply(quantityBD).multiply(BigDecimal.ONE.subtract(discount));
        return result.setScale(2, RoundingMode.HALF_UP);
    }
    
    /**
     * Determines the category of an item based on its total price.
     * 
     * @param total The total price of the item
     * @param expensiveThreshold The threshold to determine if an item is expensive
     * @return Category.EXPENSIVE if total > expensiveThreshold, otherwise Category.CHEAP
     */
    public Category determineCategory(BigDecimal total, BigDecimal expensiveThreshold) {
        if (total == null || expensiveThreshold == null) {
            throw new IllegalArgumentException("Total and threshold must not be null");
        }
        
        return total.compareTo(expensiveThreshold) > 0 ? Category.EXPENSIVE : Category.CHEAP;
    }
    
    /**
     * Extracts a numeric value from a map with the specified key.
     * 
     * @param item The map containing item data
     * @param key The key to look for in the map
     * @return The numeric value associated with the key, or null if not found
     */
    public Number extractNumber(Map<String, Object> item, String key) {
        if (item == null || key == null) {
            return null;
        }
        
        Object value = item.get(key);
        if (value instanceof Number) {
            return (Number) value;
        }
        
        return null;
    }
    
    /**
     * Converts a Number to BigDecimal for precise calculations.
     * 
     * @param number The number to convert
     * @return BigDecimal representation of the number, or null if input is null
     */
    public BigDecimal toBigDecimal(Number number) {
        if (number == null) {
            return null;
        }
        return new BigDecimal(number.toString());
    }
}