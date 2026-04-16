package com.processor.model;

/**
 * Encapsulates processing options for data calculation.
 * This class provides type-safe access to configuration options like discount rates.
 */
public class ProcessingOptions {

    private static final double DEFAULT_DISCOUNT = 0.0;
    private static final double MAX_DISCOUNT = 1.0;
    private static final double MIN_DISCOUNT = 0.0;

    private final double discount;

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
     * @throws IllegalArgumentException if discount is out of valid range
     */
    public ProcessingOptions(double discount) {
        if (discount < MIN_DISCOUNT || discount > MAX_DISCOUNT) {
            throw new IllegalArgumentException(
                "Discount must be between " + MIN_DISCOUNT + " and " + MAX_DISCOUNT + ": " + discount
            );
        }
        this.discount = discount;
    }

    /**
     * Returns the discount rate.
     *
     * @return the discount rate (0.0 to 1.0)
     */
    public double getDiscount() {
        return discount;
    }

    /**
     * Returns the multiplier factor based on the discount (1 - discount).
     *
     * @return the multiplier factor
     */
    public double getMultiplier() {
        return 1.0 - discount;
    }

    @Override
    public String toString() {
        return "ProcessingOptions{discount=" + discount + "}";
    }
}
