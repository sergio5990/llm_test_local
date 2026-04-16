import java.math.BigDecimal;

/**
 * Immutable record representing a processed item with name, total and category.
 */
public record ProcessedItem(String name, BigDecimal total, Category category) {
    
    /**
     * Creates a new ProcessedItem with the specified properties.
     *
     * @param name The name of the item
     * @param total The calculated total for the item
     * @param category The category of the item (EXPENSIVE or CHEAP)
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
