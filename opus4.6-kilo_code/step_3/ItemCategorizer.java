// File: ItemCategorizer.java

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Stateless service that assigns a price category to a computed total.
 *
 * <p>Current rule: totals above the configurable threshold are labelled
 * {@link ItemCategory#EXPENSIVE}; all others are labelled {@link ItemCategory#CHEAP}.</p>
 *
 * @author refactored
 */
public final class ItemCategorizer {

    /** Default threshold that separates "cheap" from "expensive". */
    private static final BigDecimal DEFAULT_THRESHOLD = new BigDecimal("100.00");

    private final BigDecimal threshold;

    /**
     * Creates a categorizer with the {@linkplain #DEFAULT_THRESHOLD default threshold} (100).
     */
    public ItemCategorizer() {
        this(DEFAULT_THRESHOLD);
    }

    /**
     * Creates a categorizer with a custom threshold.
     *
     * @param threshold the boundary value; totals strictly above this are
     *                  {@link ItemCategory#EXPENSIVE} (must not be {@code null})
     * @throws NullPointerException     if {@code threshold} is {@code null}
     * @throws IllegalArgumentException if {@code threshold} is negative
     */
    public ItemCategorizer(BigDecimal threshold) {
        Objects.requireNonNull(threshold, "threshold must not be null");
        if (threshold.signum() < 0) {
            throw new IllegalArgumentException("threshold must be >= 0, got: " + threshold);
        }
        this.threshold = threshold;
    }

    /**
     * Returns the threshold used by this categorizer.
     *
     * @return the threshold value, never {@code null}
     */
    public BigDecimal getThreshold() {
        return threshold;
    }

    /**
     * Returns a category for the given total.
     *
     * @param total the computed total (&ge; 0, must not be {@code null})
     * @return {@link ItemCategory#EXPENSIVE} if {@code total > threshold},
     *         otherwise {@link ItemCategory#CHEAP}
     * @throws NullPointerException if {@code total} is {@code null}
     */
    public ItemCategory categorize(BigDecimal total) {
        Objects.requireNonNull(total, "total must not be null");
        return total.compareTo(threshold) > 0 ? ItemCategory.EXPENSIVE : ItemCategory.CHEAP;
    }
}
