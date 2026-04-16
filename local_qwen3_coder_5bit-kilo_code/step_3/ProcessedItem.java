import java.math.BigDecimal;

/**
 * Data Transfer Object representing a processed item.
 */
public record ProcessedItem(String name, BigDecimal total, Category category) {
    
    /**
     * Constructs a new ProcessedItem.
     * 
     * @param name The name of the item
     * @param total The total price of the item
     * @param category The category of the item
     */
    public ProcessedItem {
        // Validation can be added here if needed
        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }
        if (total == null) {
            throw new IllegalArgumentException("Total cannot be null");
        }
        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }
    }
}