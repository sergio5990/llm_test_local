import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Handles price-related calculations for order items.
 *
 * <p>This class computes totals using {@link BigDecimal} to avoid floating-point
 * precision issues, and rounds results to two decimal places.
 * It also categorizes items based on a configurable threshold.</p>
 */
public class PriceCalculator {

    /** Default threshold for categorizing an item as "expensive". */
    public static final BigDecimal DEFAULT_EXPENSIVE_THRESHOLD = new BigDecimal("100.00");

    /** Rounding mode for monetary calculations. */
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

    /** Scale for monetary values (2 decimal places). */
    private static final int MONETARY_SCALE = 2;

    private final BigDecimal expensiveThreshold;

    /**
     * Constructs a PriceCalculator with the default expensive threshold ($100.00).
     */
    public PriceCalculator() {
        this(DEFAULT_EXPENSIVE_THRESHOLD);
    }

    /**
     * Constructs a PriceCalculator with a configurable expensive threshold.
     *
     * @param expensiveThreshold the threshold above which items are categorized as "expensive"
     * @throws NullPointerException if threshold is null
     * @throws IllegalArgumentException if threshold is negative
     */
    public PriceCalculator(BigDecimal expensiveThreshold) {
        this.expensiveThreshold = Objects.requireNonNull(expensiveThreshold, "Expensive threshold cannot be null");
        if (this.expensiveThreshold.signum() < 0) {
            throw new IllegalArgumentException("Expensive threshold cannot be negative: " + this.expensiveThreshold);
        }
    }

    /**
     * Calculates the total price after applying the discount, rounded to 2 decimal places.
     *
     * @param price the unit price, must be non-negative
     * @param quantity the quantity, must be non-negative
     * @param discount the discount rate (0.0 to 1.0), defaults to 0.0 if null
     * @return the calculated total after discount, rounded to 2 decimal places
     * @throws IllegalArgumentException if price or quantity is negative, or discount is out of range
     */
    public BigDecimal calculateTotal(BigDecimal price, int quantity, BigDecimal discount) {
        Objects.requireNonNull(price, "Price cannot be null");
        if (price.signum() < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative: " + quantity);
        }

        BigDecimal discountRate = (discount != null) ? discount : BigDecimal.ZERO;
        if (discountRate.signum() < 0 || discountRate.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("Discount must be between 0.0 and 1.0: " + discountRate);
        }

        BigDecimal multiplier = BigDecimal.ONE.subtract(discountRate);
        return price
                .multiply(BigDecimal.valueOf(quantity))
                .multiply(multiplier)
                .setScale(MONETARY_SCALE, ROUNDING_MODE);
    }

    /**
     * Categorizes an item based on its total value.
     *
     * @param total the calculated total value
     * @return "expensive" if total exceeds the configured threshold, otherwise "cheap"
     * @throws NullPointerException if total is null
     */
    public String categorize(BigDecimal total) {
        Objects.requireNonNull(total, "Total cannot be null");
        return total.compareTo(expensiveThreshold) > 0 ? "expensive" : "cheap";
    }
}
