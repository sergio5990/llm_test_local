import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Handles price-related calculations for order items.
 * 
 * <p>This class is responsible for computing totals based on price, quantity,
 * and optional discount values. It also categorizes items based on their total.</p>
 */
public class PriceCalculator {

    private static final Logger logger = Logger.getLogger(PriceCalculator.class.getName());

    /** Threshold for categorizing an item as "expensive". */
    private static final double EXPENSIVE_THRESHOLD = 100.0;

    /**
     * Calculates the total price after applying the discount.
     *
     * @param price the unit price, must be non-negative
     * @param quantity the quantity, must be non-negative
     * @param discount the discount rate (0.0 to 1.0), defaults to 0.0 if null
     * @return the calculated total after discount
     * @throws IllegalArgumentException if price or quantity is negative, or discount is out of range
     */
    public double calculateTotal(double price, int quantity, Double discount) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative: " + quantity);
        }

        double discountRate = (discount != null) ? discount : 0.0;
        if (discountRate < 0.0 || discountRate > 1.0) {
            throw new IllegalArgumentException("Discount must be between 0.0 and 1.0: " + discountRate);
        }

        return price * quantity * (1.0 - discountRate);
    }

    /**
     * Categorizes an item based on its total value.
     *
     * @param total the calculated total value
     * @return "expensive" if total exceeds the threshold, otherwise "cheap"
     */
    public String categorize(double total) {
        return total > EXPENSIVE_THRESHOLD ? "expensive" : "cheap";
    }
}
