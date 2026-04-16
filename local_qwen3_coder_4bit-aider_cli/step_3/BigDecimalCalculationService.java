import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Service responsible for calculating totals and applying discounts to data items.
 */
public class BigDecimalCalculationService {
    private static final Logger logger = Logger.getLogger(BigDecimalCalculationService.class.getName());

    /**
     * Calculates the total for an item with optional discount.
     *
     * @param item The data item containing price and quantity
     * @param options Map containing processing options such as "discount"
     * @return The calculated total after applying discount
     * @throws IllegalArgumentException if item is null or contains invalid data types
     */
    public BigDecimal calculateTotal(Map<String, Object> item, Map<String, Object> options) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        if (!item.containsKey("price") || !item.containsKey("quantity")) {
            throw new IllegalArgumentException("Item must contain price and quantity fields");
        }
        
        try {
            BigDecimal price = new BigDecimal(item.get("price").toString());
            int quantity = Integer.parseInt(item.get("quantity").toString());
            
            // Validate price and quantity
            if (price.compareTo(BigDecimal.ZERO) < 0 || quantity < 0) {
                throw new IllegalArgumentException("Price and quantity must be non-negative");
            }
            
            BigDecimal discount = BigDecimal.ZERO;
            if (options != null && options.containsKey("discount")) {
                discount = new BigDecimal(options.get("discount").toString());
            }
            
            // Validate discount
            if (discount.compareTo(BigDecimal.ZERO) < 0 || discount.compareTo(BigDecimal.ONE) > 0) {
                logger.log(Level.WARNING, "Invalid discount value: {0}. Using 0.0 instead.", discount);
                discount = BigDecimal.ZERO;
            }
            
            BigDecimal total = price.multiply(BigDecimal.valueOf(quantity))
                                    .multiply(BigDecimal.ONE.subtract(discount))
                                    .setScale(2, RoundingMode.HALF_UP);
            
            return total;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid data types in item: " + item, e);
        } catch (ClassCastException e) {
            throw new IllegalArgumentException("Invalid data types in item: " + item, e);
        }
    }
}
