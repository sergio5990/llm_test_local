import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;

/**
 * Represents processing options for item calculations.
 */
public class ProcessingOptions {

    private static final BigDecimal ZERO = BigDecimal.ZERO;
    private static final BigDecimal ONE_HUNDREDTH = new BigDecimal("0.01");

    /** The discount rate (0.0 to 1.0, where 0.5 = 50% off). */
    private final BigDecimal discount;

    /** The threshold for categorizing items as "expensive" or "cheap". */
    private final BigDecimal expensiveThreshold;

    /** Default threshold value of 100.00. */
    private static final BigDecimal DEFAULT_EXPENSIVE_THRESHOLD = new BigDecimal("100.00");

    /**
     * Constructs ProcessingOptions with the specified discount and default threshold.
     *
     * @param discount the discount rate (0.0 to 1.0, where 0.5 = 50% off)
     * @throws IllegalArgumentException if discount is outside valid range [0.0, 1.0]
     */
    public ProcessingOptions(BigDecimal discount) {
        this(discount, DEFAULT_EXPENSIVE_THRESHOLD);
    }

    /**
     * Constructs ProcessingOptions with the specified discount and threshold.
     *
     * @param discount the discount rate (0.0 to 1.0, where 0.5 = 50% off)
     * @param expensiveThreshold the threshold for categorizing items (must be non-negative)
     * @throws IllegalArgumentException if discount is outside valid range or threshold is negative
     */
    public ProcessingOptions(BigDecimal discount, BigDecimal expensiveThreshold) {
        if (discount.compareTo(ZERO) < 0 || discount.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("Discount must be between 0.0 and 1.0: " + discount);
        }
        if (expensiveThreshold.compareTo(ZERO) < 0) {
            throw new IllegalArgumentException("Expensive threshold must be non-negative: " + expensiveThreshold);
        }
        this.discount = discount;
        this.expensiveThreshold = expensiveThreshold.setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Constructs ProcessingOptions from a Map.
     * If the map is null or doesn't contain "discount", defaults to 0.0.
     * If the map contains "expensiveThreshold", uses that value; otherwise defaults to 100.00.
     *
     * @param map the source map containing optional "discount" and "expensiveThreshold" keys
     * @return a new ProcessingOptions instance (never null)
     */
    public static ProcessingOptions fromMap(Map<String, Object> map) {
        if (map == null) {
            return new ProcessingOptions(BigDecimal.ZERO);
        }

        Number discountNum = (Number) map.get("discount");
        BigDecimal discount = (discountNum != null) ? new BigDecimal(discountNum.toString()) : BigDecimal.ZERO;

        Number thresholdNum = (Number) map.get("expensiveThreshold");
        BigDecimal expensiveThreshold = (thresholdNum != null) 
            ? new BigDecimal(thresholdNum.toString())
            : DEFAULT_EXPENSIVE_THRESHOLD;

        return new ProcessingOptions(discount, expensiveThreshold);
    }

    /**
     * Returns the discount rate.
     *
     * @return the discount (0.0 to 1.0)
     */
    public BigDecimal getDiscount() {
        return discount;
    }

    /**
     * Returns the expensive threshold.
     *
     * @return the threshold for categorizing items (default 100.00)
     */
    public BigDecimal getExpensiveThreshold() {
        return expensiveThreshold;
    }

    /**
     * Calculates the final price after applying the discount.
     * The result is rounded to 2 decimal places using HALF_UP rounding.
     *
     * @param subtotal the pre-discount total as BigDecimal
     * @return the discounted price rounded to 2 decimal places
     */
    public BigDecimal applyDiscount(BigDecimal subtotal) {
        if (subtotal == null) {
            throw new IllegalArgumentException("Subtotal cannot be null");
        }
        BigDecimal factor = BigDecimal.ONE.subtract(discount);
        return subtotal.multiply(factor).setScale(2, RoundingMode.HALF_UP);
    }

    /**
     * Determines the category for an item based on its total price.
     *
     * @param total the calculated total price as BigDecimal
     * @return EXPENSIVE if total > threshold, otherwise CHEAP
     */
    public Category determineCategory(BigDecimal total) {
        if (total == null) {
            throw new IllegalArgumentException("Total cannot be null");
        }
        return (total.compareTo(expensiveThreshold) > 0) ? Category.EXPENSIVE : Category.CHEAP;
    }

    @Override
    public String toString() {
        return "ProcessingOptions{discount=" + discount + ", expensiveThreshold=" + expensiveThreshold + "}";
    }
}

