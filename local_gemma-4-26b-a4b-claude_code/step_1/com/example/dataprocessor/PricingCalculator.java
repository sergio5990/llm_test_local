package com.example.dataprocessor;

import java.util.logging.Logger;

/**
 * Service responsible for calculating item totals and determining categories.
 */
public class PricingCalculator {
    private static final Logger LOGGER = Logger.getLogger(PricingCalculator.class.getName());
    private static final double EXPENSIVE_THRESHOLD = 100.0;

    /**
     * Calculates the total price for an item, applying a discount if provided.
     *
     * @param item The item to calculate the total for.
     * @param discount The discount percentage (e.g., 0.1 for 10%).
     * @return The calculated total price.
     */
    public double calculateTotal(Item item, double discount) {
        double total = item.price() * item.quantity() * (1 - discount);
        LOGGER.fine(() -> String.format("Calculated total for %s: %.2f", item.name(), total));
        return total;
    }

    /**
     * Determines the category of an item based on its total price.
     *
     * @param total The total price of the item.
     * @return The category ("expensive" or "cheap").
     */
    public String determineCategory(double total) {
        return total > EXPENSIVE_THRESHOLD ? "expensive" : "cheap";
    }
}
