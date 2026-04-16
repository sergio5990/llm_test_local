/**
 * Service class responsible for categorizing items based on their total price.
 * Uses configurable thresholds to determine categories.
 */
public class CategoryClassifier {
    
    /** Default threshold for expensive category */
    private static final double DEFAULT_EXPENSIVE_THRESHOLD = 100.0;
    
    /** Standard category for items above threshold */
    public static final String CATEGORY_EXPENSIVE = "premium";
    
    /** Standard category for items at or below threshold */
    public static final String CATEGORY_STANDARD = "standard";
    
    private final double expensiveThreshold;
    
    /**
     * Creates a CategoryClassifier with the default threshold of 100.0.
     */
    public CategoryClassifier() {
        this(DEFAULT_EXPENSIVE_THRESHOLD);
    }
    
    /**
     * Creates a CategoryClassifier with a custom threshold.
     *
     * @param expensiveThreshold The price above which items are classified as "premium"
     * @throws IllegalArgumentException If threshold is negative
     */
    public CategoryClassifier(double expensiveThreshold) {
        if (expensiveThreshold < 0) {
            throw new IllegalArgumentException("Expensive threshold cannot be negative");
        }
        this.expensiveThreshold = expensiveThreshold;
    }
    
    /**
     * Determines the category for an item based on its total price.
     * Items with total > threshold are classified as "premium", others as "standard".
     *
     * @param total The calculated total price of the item
     * @return The category name ("premium" or "standard")
     */
    public String classify(double total) {
        return total > expensiveThreshold ? CATEGORY_EXPENSIVE : CATEGORY_STANDARD;
    }
    
    /**
     * Returns the current threshold for expensive items.
     *
     * @return The threshold value
     */
    public double getExpensiveThreshold() {
        return expensiveThreshold;
    }
}
