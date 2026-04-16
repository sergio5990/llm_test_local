package com.example.dataprocessor;

import java.math.BigDecimal;

/**
 * Represents the result of processing an item, including its calculated total and category using BigDecimal for precision.
 */
public record ProcessedItem(String name, BigDecimal total, Category category) {
    /**
     * Constructs a ProcessedItem.
     *
     * @param name The name of the item.
     * @param total The calculated total price after discounts.
     * @param category The category based on the total (e.g., EXPENSIVE or CHEAP).
     */
    public ProcessedItem {
        if (name == null) name = "Unnamed";
        if (total == null) throw new IllegalArgumentException("Total cannot be null");
        if (category == null) throw new IllegalArgumentException("Category cannot be null");
    }
}
