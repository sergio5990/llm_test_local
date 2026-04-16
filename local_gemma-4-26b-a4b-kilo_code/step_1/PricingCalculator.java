
/**
 * Responsible for performing calculations related to product pricing.
 */
public class PricingCalculator {

    private static final double DEFAULT_DISCOUNT = 0.0;

    /**
     * Calculates the total price for a product item, applying an optional discount.
     *
     * @param item     the {@link ProductItem} to calculate for
     * @param discount the discount percentage (e.g., 0.1 for 10%)
     * @return the calculated total price after discount
     */
    public double calculateTotal(ProductItem item, double discount) {
        if (item == null) {
            throw new IllegalArgumentException("Product item cannot be null");
        }
        double appliedDiscount = (discount < 0 || discount > 1) ? DEFAULT_DISCOUNT : discount;
        return item.getPrice() * item.getQuantity() * (1 - appliedDiscount);
    }
}
