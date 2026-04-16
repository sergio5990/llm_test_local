/**
 * Represents the category of a processed item.
 */
public enum Category {
    /**
     * Item is considered expensive (total > threshold).
     */
    EXPENSIVE,

    /**
     * Item is considered cheap (total <= threshold).
     */
    CHEAP;

    /**
     * Returns a display string for this category.
     *
     * @return the lowercase name of this category
     */
    public String toDisplayString() {
        return name().toLowerCase();
    }

    /**
     * Parses a string to a Category.
     *
     * @param value the string value to parse
     * @return the corresponding Category, or throws IllegalArgumentException if invalid
     */
    public static Category fromString(String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Category string cannot be null or empty");
        }
        try {
            return Category.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid category: " + value, e);
        }
    }
}
