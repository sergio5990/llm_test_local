import java.util.Map;

/**
 * Service class responsible for calculating item totals.
 * Handles price, quantity, and discount calculations with proper validation.
 */
public class CalculationService {
    
    /**
     * Calculates the total price for an item after applying discount.
     * Formula: total = price × quantity × (1 - discount)
     *
     * @param item     A map containing "price" and "quantity" keys with Number values
     * @param discount The discount rate as a decimal (e.g., 0.1 for 10% discount)
     * @return The calculated total price after discount
     * @throws InvalidDataException If the item is null, missing required fields, or contains invalid values
     * @throws ProcessingException  If an unexpected error occurs during calculation
     */
    public double calculateTotal(Map<String, Object> item, double discount)
            throws InvalidDataException, ProcessingException {
        if (item == null) {
            throw new InvalidDataException("Item cannot be null");
        }
        
        // Validate price field exists and is valid
        if (!item.containsKey("price")) {
            throw new InvalidDataException("Missing required field", "price");
        }
        
        Object priceObj = item.get("price");
        if (priceObj == null) {
            throw new InvalidDataException("Price value is null", "price");
        }
        
        double price;
        try {
            if (!(priceObj instanceof Number)) {
                throw new InvalidDataException("Price must be a Number, got: " + priceObj.getClass().getName(), "price");
            }
            price = ((Number) priceObj).doubleValue();
        } catch (ClassCastException e) {
            throw new ProcessingException("Failed to convert price to Number", e);
        }
        
        if (price < 0) {
            throw new InvalidDataException("Price cannot be negative", "price");
        }
        
        // Validate quantity field exists and is valid
        if (!item.containsKey("quantity")) {
            throw new InvalidDataException("Missing required field", "quantity");
        }
        
        Object quantityObj = item.get("quantity");
        if (quantityObj == null) {
            throw new InvalidDataException("Quantity value is null", "quantity");
        }
        
        int quantity;
        try {
            if (!(quantityObj instanceof Number)) {
                throw new InvalidDataException("Quantity must be a Number, got: " + quantityObj.getClass().getName(), "quantity");
            }
            quantity = ((Number) quantityObj).intValue();
        } catch (ClassCastException e) {
            throw new ProcessingException("Failed to convert quantity to Number", e);
        }
        
        if (quantity < 0) {
            throw new InvalidDataException("Quantity cannot be negative", "quantity");
        }
        
        // Calculate subtotal
        double subtotal = price * quantity;
        
        // Apply discount
        return subtotal * (1.0 - discount);
    }
}
