// File: ItemCategory.java

/**
 * Price category assigned to a processed item based on its computed total.
 *
 * @author refactored
 */
public enum ItemCategory {

    /** Total is at or below the categorization threshold. */
    CHEAP("cheap"),

    /** Total is strictly above the categorization threshold. */
    EXPENSIVE("expensive");

    private final String label;

    ItemCategory(String label) {
        this.label = label;
    }

    /**
     * Returns the human-readable label for this category.
     *
     * @return lowercase category label (e.g. {@code "cheap"} or {@code "expensive"})
     */
    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
