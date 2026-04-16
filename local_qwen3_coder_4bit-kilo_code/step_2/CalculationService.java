import java.util.Map;

/**
 * Service class for performing calculations on data items.
 * This class handles all mathematical operations and logic related to price calculations,
 * including discount application and total amount computation.
 */
public class CalculationService {
    
    /**
     * Calculates the total price for an item after applying discount.
     *
     * @param item The data item containing price and quantity information
     * @param discount The discount rate to apply (0.0 to 1.0)
     * @return The calculated total amount for the item
     * @throws IllegalArgumentException if item is null or contains invalid data types
     */
    public double calculateTotal(Map<String, Object> item, double discount) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        Object priceObj = item.get("price");
        Object quantityObj = item.get("quantity");
        
        if (priceObj == null || quantityObj == null) {
            throw new IllegalArgumentException("Item must contain 'price' and 'quantity' fields");
        }
        
        try {
            // Add better type validation before casting
            if (!(priceObj instanceof Number)) {
                throw new IllegalArgumentException("Price must be a numeric value, got: " + priceObj.getClass().getSimpleName());
            }
            
            if (!(quantityObj instanceof Number)) {
                throw new IllegalArgumentException("Quantity must be a numeric value, got: " + quantityObj.getClass().getSimpleName());
            }
            
            double price = ((Number) priceObj).doubleValue();
            int quantity = ((Number) quantityObj).intValue();
            
            if (price < 0 || quantity < 0) {
                throw new IllegalArgumentException("Price and quantity must be non-negative");
            }
            
            return price * quantity * (1 - discount);
        } catch (ClassCastException e) {
            throw new IllegalArgumentException("Invalid data types for price or quantity", e);
        }
    }
    
    /**
     * Determines the category of an item based on its total amount.
     *
     * @param total The calculated total amount for the item
     * @return "expensive" if total > 100, otherwise "cheap"
     */
    public String getCategory(double total) {
        return total > 100 ? "expensive" : "cheap";
    }
}