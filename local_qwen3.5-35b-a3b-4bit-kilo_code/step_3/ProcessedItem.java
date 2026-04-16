import java.math.BigDecimal;

/**
 * Represents a processed item with calculated total and category.
 * This is an immutable record class.
 */
public record ProcessedItem(
    /** The item's name. */
    String name,

    /** The calculated total price after discount (rounded to 2 decimal places). */
    BigDecimal total,

    /** The item's category (EXPENSIVE or CHEAP). */
    Category category
) {

    /**
     * Constructs a ProcessedItem with the specified name, total, and category.
     *
     * @param name      the item's name (must not be null or empty)
     * @param total     the calculated total price after discount (must not be negative)
     * @param category  the item's category (EXPENSIVE or CHEAP, must not be null)
     */
    public ProcessedItem {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (total.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Total cannot be negative: " + total);
        }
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
     * @return the total as BigDecimal
     */
    public BigDecimal getTotal() {
        return total;
    }

    /**
     * Returns the item's category.
     *
     * @return the category (EXPENSIVE or CHEAP)
     */
    public Category getCategory() {
        return category;
    }

    /**
     * Returns a display string for the category.
     *
     * @return lowercase category name (e.g., "expensive" or "cheap")
     */
    public String toDisplayString() {
        return category.toDisplayString();
    }

    @Override
    public String toString() {
        return "ProcessedItem{name='" + name + "', total=" + total + ", category=" + category + "}";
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
        map.put("category", category.toDisplayString());
        return map;
    }
}
