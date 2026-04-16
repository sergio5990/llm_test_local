import java.util.Map;

/**
 * Represents processing options for item calculations.
 */
public class ProcessingOptions {

    private final double discount;

    /**
     * Constructs ProcessingOptions with the specified discount.
     *
     * @param discount the discount rate (0.0 to 1.0, where 0.5 = 50% off)
     * @throws IllegalArgumentException if discount is outside valid range [0.0, 1.0]
     */
    public ProcessingOptions(double discount) {
        if (discount < 0.0 || discount > 1.0) {
            throw new IllegalArgumentException("Discount must be between 0.0 and 1.0: " + discount);
        }
        this.discount = discount;
    }

    /**
     * Constructs ProcessingOptions from a Map.
     * If the map is null or doesn't contain "discount", defaults to 0.0.
     *
     * @param map the source map containing optional "discount" key
     * @return a new ProcessingOptions instance (never null)
     */
    public static ProcessingOptions fromMap(Map<String, Object> map) {
        if (map == null) {
            return new ProcessingOptions(0.0);
        }

        Number discountNum = (Number) map.get("discount");
        double discount = (discountNum != null) ? discountNum.doubleValue() : 0.0;

        return new ProcessingOptions(discount);
    }

    /**
     * Returns the discount rate.
     *
     * @return the discount (0.0 to 1.0)
     */
    public double getDiscount() {
        return discount;
    }

    /**
     * Calculates the final price after applying the discount.
     *
     * @param subtotal the pre-discount total
     * @return the discounted price
     */
    public double applyDiscount(double subtotal) {
        return subtotal * (1.0 - discount);
    }

    @Override
    public String toString() {
        return "ProcessingOptions{discount=" + discount + "}";
    }
}

