/**
 * Responsible for categorizing products based on their total price.
 */
public class CategoryService {

    private final java.math.BigDecimal expensiveThreshold;

    /**
     * Constructs a new CategoryService with a configurable threshold.
     *
     * @param expensiveThreshold the threshold above which a product is considered expensive
     */
    public CategoryService(java.math.BigDecimal expensiveThreshold) {
        this.expensiveThreshold = expensiveThreshold != null ? expensiveThreshold : java.math.BigDecimal.valueOf(100.0);
    }

    /**
     * Default constructor with default threshold of 100.0.
     */
    public CategoryService() {
        this(java.math.BigDecimal.valueOf(100.0));
    }

    /**
     * Determines the category for a given total price.
     *
     * @param total the total price to categorize
     * @return the category enum (EXPENSIVE or CHEAP)
     */
    public Category determineCategory(java.math.BigDecimal total) {
        if (total == null) {
            throw new IllegalArgumentException("Total cannot be null");
        }
        if (total.compareTo(expensiveThreshold) > 0) {
            return Category.EXPENSIVE;
        } else {
            return Category.CHEAP;
        }
    }
}
