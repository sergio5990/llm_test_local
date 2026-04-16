import java.util.Map;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Service responsible for calculating totals and applying discounts to data items.
 */
public class CalculationService {
    private static final Logger logger = Logger.getLogger(CalculationService.class.getName());

    /**
     * Calculates the total for an item with optional discount.
     *
     * @param item The data item containing price and quantity
     * @param options Map containing processing options such as "discount"
     * @return The calculated total after applying discount
     * @throws IllegalArgumentException if item is null or contains invalid data types
     */
    public double calculateTotal(Map<String, Object> item, Map<String, Object> options) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        if (!item.containsKey("price") || !item.containsKey("quantity")) {
            throw new IllegalArgumentException("Item must contain price and quantity fields");
        }
        
        try {
            double price = ((Number) item.get("price")).doubleValue();
            int quantity = ((Number) item.get("quantity")).intValue();
            
            // Validate price and quantity
            if (price < 0 || quantity < 0) {
                throw new IllegalArgumentException("Price and quantity must be non-negative");
            }
            
            double discount = options != null && options.containsKey("discount") ? 
                ((Number) options.get("discount")).doubleValue() : 0.0;
            
            // Validate discount
            if (discount < 0 || discount > 1) {
                logger.warning("Invalid discount value: " + discount + ". Using 0.0 instead.");
                discount = 0.0;
            }
            
            return price * quantity * (1 - discount);
        } catch (ClassCastException e) {
            throw new IllegalArgumentException("Invalid data types in item: " + item, e);
        }
    }
}
