import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Pure calculation engine for pricing, discounts, and category classification.
 *
 * <p>This class contains no I/O or side effects. Every method is deterministic
 * and operates solely on its input parameters, making it trivially testable.</p>
 */
public class CalculationEngine {

    private static final Logger LOGGER = Logger.getLogger(CalculationEngine.class.getName());

    /** Default threshold above which an item is classified as "expensive". */
    private final double categoryThreshold;

    /**
     * Constructs a {@code CalculationEngine} with the default threshold of 100.0.
     */
    public CalculationEngine() {
        this(100.0);
    }

    /**
     * Constructs a {@code CalculationEngine} with a custom category threshold.
     *
     * @param categoryThreshold the total-above-which an item is "expensive"; must be positive
     * @throws IllegalArgumentException if threshold is not positive
     */
    public CalculationEngine(double categoryThreshold) {
        if (categoryThreshold <= 0) {
            throw new IllegalArgumentException("Category threshold must be positive, got: " + categoryThreshold);
        }
        this.categoryThreshold = categoryThreshold;
    }

    /**
     * Calculates the total price after applying a discount.
     *
     * <p>Formula: {@code price * quantity * (1 - discount)}</p>
     *
     * @param price    the unit price; must be non-negative
     * @param quantity the quantity; must be non-negative
     * @param discount the discount factor (0.0 = no discount, 1.0 = free); must be in [0, 1]
     * @return the discounted total
     * @throws InvalidDiscountException if discount is outside [0, 1]
     */
    public double calculateTotal(double price, int quantity, double discount) {
        validateDiscount(discount);
        return price * quantity * (1.0 - discount);
    }

    /**
     * Classifies an item based on its total value.
     *
     * @param total the computed total for the item
     * @return "expensive" if total exceeds the configured threshold, otherwise "cheap"
     */
    public String classify(double total) {
        if (total > categoryThreshold) {
            LOGGER.fine(() -> "Item with total " + total + " classified as expensive");
            return "expensive";
        }
        LOGGER.fine(() -> "Item with total " + total + " classified as cheap");
        return "cheap";
    }

    /**
     * Validates that a discount value is within the acceptable range.
     *
     * @param discount the discount to validate
     * @throws InvalidDiscountException if discount is outside [0, 1]
     */
    private void validateDiscount(double discount) {
        if (discount < 0.0 || discount > 1.0) {
            throw new InvalidDiscountException(
                    "Discount must be between 0.0 and 1.0, got: " + discount);
        }
    }
}
