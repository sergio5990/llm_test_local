import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Service class for performing calculations on data items.
 * This class handles all mathematical operations and logic related to price calculations,
 * including discount application and total amount computation.
 */
public class ImprovedCalculationService {
    private static final BigDecimal HUNDRED = new BigDecimal("100");
    private BigDecimal categoryThreshold;
    
    public ImprovedCalculationService() {
        this.categoryThreshold = HUNDRED;
    }
    
    public ImprovedCalculationService(BigDecimal categoryThreshold) {
        this.categoryThreshold = categoryThreshold;
    }
    
    /**
     * Calculates the total price for an item after applying discount.
     *
     * @param item The data item containing price and quantity information
     * @param discount The discount rate to apply (0.0 to 1.0)
     * @return The calculated total amount for the item
     * @throws IllegalArgumentException if item is null or contains invalid data types
     */
    public BigDecimal calculateTotal(Item item, double discount) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        BigDecimal price = BigDecimal.valueOf(item.getPrice());
        int quantity = item.getQuantity();
        
        if (price.compareTo(BigDecimal.ZERO) < 0 || quantity < 0) {
            throw new IllegalArgumentException("Price and quantity must be non-negative");
        }
        
        BigDecimal total = price.multiply(BigDecimal.valueOf(quantity))
                                .multiply(BigDecimal.ONE.subtract(BigDecimal.valueOf(discount)));
        
        // Round to 2 decimal places for currency
        return total.setScale(2, RoundingMode.HALF_UP);
    }
    
    /**
     * Determines the category of an item based on its total amount.
     *
     * @param total The calculated total amount for the item
     * @return "expensive" if total > 100, otherwise "cheap"
     */
    public Category getCategory(BigDecimal total) {
        return total.compareTo(categoryThreshold) > 0 ? Category.EXPENSIVE : Category.CHEAP;
    }
    
    /**
     * Sets the threshold for categorizing items as expensive or cheap.
     *
     * @param threshold The new threshold value
     */
    public void setCategoryThreshold(BigDecimal threshold) {
        this.categoryThreshold = threshold;
    }
    
    /**
     * Gets the current category threshold.
     *
     * @return The current category threshold
     */
    public BigDecimal getCategoryThreshold() {
        return this.categoryThreshold;
    }
}