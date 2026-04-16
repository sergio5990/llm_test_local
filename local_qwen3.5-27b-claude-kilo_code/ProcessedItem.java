import java.util.HashMap;
import java.util.Map;

/**
 * Represents a processed item with its calculated total and assigned category.
 * This class encapsulates the output structure of the data processing pipeline.
 */
public class ProcessedItem {
    
    private final String name;
    private final double total;
    private final String category;
    
    /**
     * Creates a new ProcessedItem with the specified properties.
     *
     * @param name     The item name (may be "Unnamed" if not provided in source data)
     * @param total    The calculated total price after discount
     * @param category The assigned category ("premium" or "standard")
     */
    public ProcessedItem(String name, double total, String category) {
        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }
        this.name = name;
        this.total = total;
        this.category = category;
    }
    
    /**
     * Converts this ProcessedItem to a Map representation.
     * This maintains compatibility with the original output format.
     *
     * @return A Map containing "name", "total", and "category" keys
     */
    public Map<String, Object> toMap() {
        Map<String, Object> result = new HashMap<>();
        result.put("name", name);
        result.put("total", total);
        result.put("category", category);
        return result;
    }
    
    /**
     * Returns the item name.
     *
     * @return The item name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Returns the calculated total price.
     *
     * @return The total price
     */
    public double getTotal() {
        return total;
    }
    
    /**
     * Returns the assigned category.
     *
     * @return The category name
     */
    public String getCategory() {
        return category;
    }
    
    @Override
    public String toString() {
        return String.format("ProcessedItem{name='%s', total=%.2f, category='%s'}", 
                name, total, category);
    }
}
