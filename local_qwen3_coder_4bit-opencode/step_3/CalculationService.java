import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

/**
 * Service class for performing calculation operations on data items.
 */
public class CalculationService {
    private static final int SCALE = 2;
    
    /**
     * Calculates the total amount for a given item with optional discount.
     *
     * @param item The data item containing price and quantity information
     * @param options Processing options that may include discount settings
     * @return The calculated total amount as BigDecimal
     * @throws IllegalArgumentException if item is null or contains invalid data types
     */
    public BigDecimal calculateTotal(Map<String, Object> item, Map<String, Object> options) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        if (!item.containsKey("price") || !item.containsKey("quantity")) {
            throw new IllegalArgumentException("Item must contain price and quantity");
        }
        
        // Validate that price and quantity are not negative
        BigDecimal price = getBigDecimalValue(item.get("price"));
        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        
        BigDecimal quantity = getBigDecimalValue(item.get("quantity"));
        if (quantity.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        
        // Calculate discount with validation
        BigDecimal discount = BigDecimal.ZERO;
        if (options != null && options.containsKey("discount")) {
            discount = getBigDecimalValue(options.get("discount"));
            if (discount.compareTo(BigDecimal.ZERO) < 0 || discount.compareTo(new BigDecimal("1")) > 0) {
                throw new IllegalArgumentException("Discount must be between 0 and 1");
            }
        }
        
        // Calculate total with rounding
        BigDecimal calculatedTotal = price.multiply(quantity)
                                          .multiply(BigDecimal.ONE.subtract(discount))
                                          .setScale(SCALE, RoundingMode.HALF_UP);
        
        return calculatedTotal;
    }
    
    /**
     * Helper method to safely extract BigDecimal values from objects.
     *
     * @param value The object containing a numeric value
     * @return The numeric value as BigDecimal
     * @throws IllegalArgumentException if the object is not convertible to number
     */
    private BigDecimal getBigDecimalValue(Object value) {
        if (value == null) {
            throw new IllegalArgumentException("Cannot extract numeric value from null");
        }
        
        if (value instanceof BigDecimal) {
            return (BigDecimal) value;
        } else if (value instanceof Number) {
            return new BigDecimal(value.toString());
        } else if (value instanceof String) {
            try {
                return new BigDecimal((String) value);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Cannot parse string to numeric: " + value, e);
            }
        } else {
            throw new IllegalArgumentException("Cannot convert object to number: " + value);
        }
    }
}