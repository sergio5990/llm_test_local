import java.math.BigDecimal;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Pure calculation engine for pricing, discounts, and category classification.
 *
 * <p>This class performs all monetary arithmetic using {@link BigDecimal}
 * to avoid floating-point rounding errors inherent in {@code double}.</p>
 *
 * <p>Every method is deterministic and operates solely on its input parameters,
 * making it trivially testable. Classification decisions are logged at {@link Level#FINE}.</p>
 */
public class CalculationEngine {

    private static final Logger LOGGER = Logger.getLogger(CalculationEngine.class.getName());

    /** Default threshold above which an item is classified as "expensive". */
    private final BigDecimal categoryThreshold;

    /**
     * Constructs a {@code CalculationEngine} with the default threshold of 100.
     */
    public CalculationEngine() {
        this(BigDecimal.valueOf(100));
    }

    /**
     * Constructs a {@code CalculationEngine} with a custom category threshold.
     *
     * @param categoryThreshold the total-above-which an item is "expensive"; must be positive
     * @throws IllegalArgumentException if threshold is not positive
     */
    public CalculationEngine(BigDecimal categoryThreshold) {
        if (categoryThreshold == null) {
            throw new IllegalArgumentException("Category threshold must not be null");
        }
        if (categoryThreshold.compareTo(BigDecimal.ZERO) <= 0) {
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
     * @return the discounted total as a {@link BigDecimal}
     * @throws IllegalArgumentException   if price or quantity is negative
     * @throws InvalidDiscountException   if discount is outside [0, 1]
     */
    public BigDecimal calculateTotal(BigDecimal price, int quantity, BigDecimal discount) {
        if (price == null) {
            throw new IllegalArgumentException("Price must not be null");
        }
        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price must be non-negative, got: " + price);
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must be non-negative, got: " + quantity);
        }
        validateDiscount(discount);
        return price
                .multiply(BigDecimal.valueOf(quantity))
                .multiply(BigDecimal.ONE.subtract(discount));
    }

    /**
     * Classifies an item based on its total value.
     *
     * @param total the computed total for the item
     * @return {@link ItemCategory#EXPENSIVE} if total exceeds the configured threshold,
     *         otherwise {@link ItemCategory#CHEAP}
     */
    public ItemCategory classify(BigDecimal total) {
        ItemCategory category;
        if (total.compareTo(categoryThreshold) > 0) {
            category = ItemCategory.EXPENSIVE;
        } else {
            category = ItemCategory.CHEAP;
        }
        ItemCategory.logClassification(total, category);
        return category;
    }

    /**
     * Validates that a discount value is within the acceptable range.
     *
     * @param discount the discount to validate
     * @throws InvalidDiscountException if discount is outside [0, 1]
     */
    private void validateDiscount(BigDecimal discount) {
        if (discount == null) {
            throw new InvalidDiscountException("Discount must not be null");
        }
        if (discount.compareTo(BigDecimal.ZERO) < 0 || discount.compareTo(BigDecimal.ONE) > 0) {
            throw new InvalidDiscountException(
                    "Discount must be between 0.0 and 1.0, got: " + discount);
        }
    }
}
