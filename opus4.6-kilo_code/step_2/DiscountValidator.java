// File: DiscountValidator.java

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Shared validation utility for discount rates.
 *
 * <p>A valid discount is a {@link BigDecimal} in the range [0, 1] inclusive.</p>
 *
 * @author refactored
 */
public final class DiscountValidator {

    private static final BigDecimal MIN_DISCOUNT = BigDecimal.ZERO;
    private static final BigDecimal MAX_DISCOUNT = BigDecimal.ONE;

    private DiscountValidator() {
        // utility class — prevent instantiation
    }

    /**
     * Validates that the given discount is in the range [0, 1].
     *
     * @param discount the discount rate to validate (must not be {@code null})
     * @throws NullPointerException     if {@code discount} is {@code null}
     * @throws IllegalArgumentException if {@code discount} is outside [0, 1]
     */
    public static void validate(BigDecimal discount) {
        Objects.requireNonNull(discount, "discount must not be null");
        if (discount.compareTo(MIN_DISCOUNT) < 0 || discount.compareTo(MAX_DISCOUNT) > 0) {
            throw new IllegalArgumentException(
                    "discount must be in [0, 1], got: " + discount);
        }
    }
}
