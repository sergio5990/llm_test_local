import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Classification categories for processed items based on total value.
 */
public enum ItemCategory {

    /** Items whose total exceeds the configured threshold. */
    EXPENSIVE,

    /** Items whose total is at or below the configured threshold. */
    CHEAP;

    private static final Logger LOGGER = Logger.getLogger(ItemCategory.class.getName());

    /**
     * Returns the canonical lowercase name for this category.
     *
     * @return the lowercase category name
     */
    @Override
    public String toString() {
        return name().toLowerCase();
    }

    /**
     * Logs a classification decision at {@link Level#FINE}.
     *
     * @param total    the computed total for the item
     * @param category the category that was selected
     */
    public static void logClassification(java.math.BigDecimal total, ItemCategory category) {
        LOGGER.fine(() -> "Item with total " + total + " classified as " + category);
    }
}
