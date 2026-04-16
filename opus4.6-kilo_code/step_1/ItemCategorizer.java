// File: ItemCategorizer.java

/**
 * Stateless service that assigns a price category to a computed total.
 *
 * <p>Current rule: totals above the configurable threshold are labelled
 * {@code "expensive"}; all others are labelled {@code "cheap"}.</p>
 *
 * @author refactored
 */
public final class ItemCategorizer {

    /** Default threshold that separates "cheap" from "expensive". */
    private static final double DEFAULT_THRESHOLD = 100.0;

    private final double threshold;

    /**
     * Creates a categorizer with the {@linkplain #DEFAULT_THRESHOLD default threshold} (100).
     */
    public ItemCategorizer() {
        this(DEFAULT_THRESHOLD);
    }

    /**
     * Creates a categorizer with a custom threshold.
     *
     * @param threshold the boundary value; totals strictly above this are "expensive"
     * @throws IllegalArgumentException if {@code threshold} is negative
     */
    public ItemCategorizer(double threshold) {
        if (threshold < 0) {
            throw new IllegalArgumentException("threshold must be >= 0, got: " + threshold);
        }
        this.threshold = threshold;
    }

    /**
     * Returns a category label for the given total.
     *
     * @param total the computed total (&ge; 0)
     * @return {@code "expensive"} if {@code total > threshold}, otherwise {@code "cheap"}
     */
    public String categorize(double total) {
        return total > threshold ? "expensive" : "cheap";
    }
}
