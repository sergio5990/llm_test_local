import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Responsible for performing calculations related to product pricing.
 */
public class PricingCalculator {

    private static final BigDecimal DEFAULT_DISCOUNT = BigDecimal.ZERO;

    /**
     * Calculates the total price for a product item, applying an optional discount.
     *
     * @param item     the {@link ProductItem} to calculate for
     * @param discount the discount percentage (e.g., 0.1 for 10%)
     * @return the calculated total price after discount as a BigDecimal with scale 2
     */
    public BigDecimal calculateTotal(ProductItem item, BigDecimal discount) {
        if (item == null) {
            throw new IllegalArgumentException("Product item cannot be null");
        }
        BigDecimal appliedDiscount = (discount.compareTo(BigDecimal.ZERO) < 0 || discount.compareTo(BigDecimal.ONE) > 0) 
                ? DEFAULT_DISCOUNT : discount;
        
        BigDecimal price = item.getPrice();
        BigDecimal quantity = BigDecimal.valueOf(item.getQuantity());
        BigDecimal multiplier = BigDecimal.ONE.subtract(appliedDiscount);
        
        return price.multiply(quantity).multiply(multiplier)
                    .setScale(2, RoundingMode.HALF_UP);
    }
}
