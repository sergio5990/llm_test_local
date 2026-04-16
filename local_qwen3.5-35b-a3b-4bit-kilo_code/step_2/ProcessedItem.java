import java.util.Objects;

/**
 * Represents a processed item with calculated total and category.
 */
public class ProcessedItem {

    private final String name;
    private final double total;
    private final String category;

    /**
     * Constructs a ProcessedItem with the specified name, total, and category.
     *
     * @param name      the item's name
     * @param total     the calculated total price after discount
     * @param category  the item's category ("expensive" or "cheap")
     */
    public ProcessedItem(String name, double total, String category) {
        Objects.requireNonNull(name, "Name cannot be null");
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (total < 0) {
            throw new IllegalArgumentException("Total cannot be negative: " + total);
        }
        Objects.requireNonNull(category, "Category cannot be null");
        if (!category.equals("expensive") && !category.equals("cheap")) {
            throw new IllegalArgumentException("Category must be 'expensive' or 'cheap': " + category);
        }
        this.name = name;
        this.total = total;
        this.category = category;
    }

    /**
     * Returns the item's name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the calculated total price.
     *
     * @return the total
     */
    public double getTotal() {
        return total;
    }

    /**
     * Returns the item's category.
     *
     * @return the category ("expensive" or "cheap")
     */
    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "ProcessedItem{name='" + name + "', total=" + total + ", category='" + category + "'}";
    }

    /**
     * Converts this ProcessedItem to a Map representation.
     *
     * @return a Map with "name", "total", and "category" keys
     */
    public java.util.Map<String, Object> toMap() {
        java.util.Map<String, Object> map = new java.util.HashMap<>();
        map.put("name", name);
        map.put("total", total);
        map.put("category", category);
        return map;
    }
}
