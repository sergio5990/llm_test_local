package com.example.dataprocessor;

import java.math.BigDecimal;
import java.util.logging.Logger;

/**
 * Service responsible for calculating item totals and determining categories using BigDecimal for precision.
 */
public class PricingCalculator {
    private static final Logger LOGGER = Logger.getLogger(PricingCalculator.class.getName());
    private static final BigDecimal EXPENSIVE_THRESHOLD = new BigDecimal("100.0");

    /**
     * Calculates the total price for an item, applying a discount if provided.
     *
     * @param item The item to calculate the total for.
     * @param discount The discount percentage (e.g., 0.1 for 10%). Must be between 0 and 1.
     * @return The calculated total price as a BigDecimal.
     * @throws IllegalArgumentException if discount is not between 0 and 1.
     */
    public BigDecimal calculateTotal(Item item, BigDecimal discount) {
        if (discount == null || discount.compareTo(BigDecimal.ZERO) < 0 || discount.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("Discount must be between 0 and 1");
        }

        BigDecimal price = item.price();
        BigDecimal quantity = BigDecimal.valueOf(item.quantity());
        BigDecimal multiplier = BigDecimal.ONE.subtract(discount);

        BigDecimal total = price.multiply(quantity).multiply(multiplier);

        LOGGER.fine(() -> String.format("Calculated total for %s: %s", item.name(), total.toPlainString()));
        return total;
    }

    /**
     * Determines the category of an item based on its total price.
     *
     * @param total The total price of the item.
     * @return The category ("expensive" or "cheap").
     */
    public String determineCategory(BigDecimal total) {
        return total.compareTo(EXPENSIVE_THRESHOLD) > 0 ? "expensive" : "cheap";
    }
}
