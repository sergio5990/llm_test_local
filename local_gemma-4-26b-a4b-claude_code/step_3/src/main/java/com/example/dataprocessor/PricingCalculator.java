package com.example.dataprocessor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service responsible for calculating item totals and determining categories using BigDecimal for precision.
 */
public class PricingCalculator {
    private static final Logger LOGGER = Logger.getLogger(PricingCalculator.class.getName());

    /**
     * Calculates the total price for an item, applying a discount if provided.
     *
     * @param item The item to calculate the total for.
     * @param discount The discount percentage (e.g., 0.1 for 10%). Must be between 0 and 1.
     * @return The calculated total price as a BigDecimal, rounded to 2 decimal places.
     * @throws IllegalArgumentException if discount is not between 0 and 1.
     * @throws IllegalStateException if the calculated total is negative.
     */
    public BigDecimal calculateTotal(Item item, BigDecimal discount) {
        if (discount == null || discount.compareTo(BigDecimal.ZERO) < 0 || discount.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException("Discount must be between 0 and 1");
        }

        BigDecimal price = item.price();
        BigDecimal quantity = BigDecimal.valueOf(item.quantity());
        BigDecimal multiplier = BigDecimal.ONE.subtract(discount);

        BigDecimal total = price.multiply(quantity).multiply(multiplier)
                .setScale(2, RoundingMode.HALF_UP);

        if (total.signum() < 0) {
            throw new IllegalStateException("Calculated total cannot be negative");
        }

        LOGGER.log(Level.FINE, "Calculated total for {0}: {1}", new Object[]{item.name(), total.toPlainString()});
        return total;
    }

    /**
     * Determines the category of an item based on its total price and a threshold.
     *
     * @param total The total price of the item.
     * @param threshold The threshold above which an item is considered expensive.
     * @return The category (EXPENSIVE or CHEAP).
     */
    public Category determineCategory(BigDecimal total, BigDecimal threshold) {
        return total.compareTo(threshold) > 0 ? Category.EXPENSIVE : Category.CHEAP;
    }
}
