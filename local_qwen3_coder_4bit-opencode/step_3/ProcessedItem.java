import java.math.BigDecimal;

/**
 * Immutable record representing a processed item with name, total amount and category.
 */
public record ProcessedItem(String name, BigDecimal total, Category category) {
    
    /**
     * Constructs a new ProcessedItem record.
     *
     * @param name The product name
     * @param total The calculated total amount (BigDecimal)
     * @param category The category (EXPENSIVE or CHEAP)
     */
    public ProcessedItem {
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