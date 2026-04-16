// File: PriceCalculator.java

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Stateless service that computes the discounted total for an {@link Item}.
 *
 * <p>Formula: {@code price × quantity × (1 − discount)}</p>
 *
 * @author refactored
 */
public final class PriceCalculator {

    /** Scale used for monetary rounding. */
    private static final int MONETARY_SCALE = 2;

    /**
     * Computes the total price for the given item after applying a discount.
     *
     * @param item     the line item (must not be {@code null})
     * @param discount discount rate in the range [0, 1] (e.g. 0.1 = 10 %), must not be {@code null}
     * @return the discounted total (&ge; 0), rounded to 2 decimal places using {@link RoundingMode#HALF_UP}
     * @throws NullPointerException     if {@code item} or {@code discount} is {@code null}
     * @throws IllegalArgumentException if {@code discount} is outside [0, 1]
     */
    public BigDecimal calculateTotal(Item item, BigDecimal discount) {
        Objects.requireNonNull(item, "item must not be null");
        DiscountValidator.validate(discount);

        return item.getPrice()
                .multiply(BigDecimal.valueOf(item.getQuantity()))
                .multiply(BigDecimal.ONE.subtract(discount))
                .setScale(MONETARY_SCALE, RoundingMode.HALF_UP);
    }
}
