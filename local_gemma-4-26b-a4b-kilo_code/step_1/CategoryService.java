
/**
 * Responsible for categorizing products based on their total price.
 */
public class CategoryService {

    private static final double EXPENSIVE_THRESHOLD = 100.0;
    private static final String CATEGORY_EXPENSIVE = "expensive";
    private static final String CATEGORY_CHEAP = "cheap";

    /**
     * Determines the category for a given total price.
     *
     * @param total the total price to categorize
     * @return the category string ("expensive" or "cheap")
     */
    public String determineCategory(double total) {
        if (total > EXPENSIVE_THRESHOLD) {
            return CATEGORY_EXPENSIVE;
        } else {
            return CATEGORY_CHEAP;
        }
    }
}
