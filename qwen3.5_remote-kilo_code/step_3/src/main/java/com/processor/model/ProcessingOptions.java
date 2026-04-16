package com.processor.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Encapsulates processing options for data calculation.
 * This class provides type-safe access to configuration options like discount rates using BigDecimal.
 */
public class ProcessingOptions {

    private static final BigDecimal DEFAULT_DISCOUNT = BigDecimal.ZERO;
    private static final BigDecimal MAX_DISCOUNT = new BigDecimal("1.0");
    private static final BigDecimal MIN_DISCOUNT = BigDecimal.ZERO;

    private final BigDecimal discount;

    /**
     * Constructs a new ProcessingOptions with the default discount rate (0.0).
     */
    public ProcessingOptions() {
        this(DEFAULT_DISCOUNT);
    }

    /**
     * Constructs a new ProcessingOptions with the specified discount rate.
     *
     * @param discount the discount rate (must be between 0.0 and 1.0 inclusive)
     * @throws IllegalArgumentException if discount is out of valid range or null
     */
    public ProcessingOptions(BigDecimal discount) {
        if (discount == null) {
            throw new IllegalArgumentException("Discount cannot be null");
        }
        if (discount.compareTo(MIN_DISCOUNT) < 0 || discount.compareTo(MAX_DISCOUNT) > 0) {
            throw new IllegalArgumentException(
                "Discount must be between " + MIN_DISCOUNT + " and " + MAX_DISCOUNT + ": " + discount
            );
        }
        this.discount = discount.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

    /**
     * Returns the discount rate.
     *
     * @return the discount rate (0.0 to 1.0)
     */
    public BigDecimal getDiscount() {
        return discount;
    }

    /**
     * Returns the multiplier factor based on the discount (1 - discount).
     *
     * @return the multiplier factor
     */
    public BigDecimal getMultiplier() {
        return BigDecimal.ONE.subtract(discount);
    }

    @Override
    public String toString() {
        return "ProcessingOptions{discount=" + discount + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProcessingOptions that = (ProcessingOptions) o;
        return Objects.equals(discount, that.discount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(discount);
    }
}
