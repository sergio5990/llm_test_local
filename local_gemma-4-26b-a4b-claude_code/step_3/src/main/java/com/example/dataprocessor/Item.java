package com.example.dataprocessor;

import java.math.BigDecimal;

/**
 * Represents an item with its pricing and quantity information using BigDecimal for precision.
 */
public record Item(String name, BigDecimal price, int quantity) {
    /**
     * Constructs an Item.
     *
     * @param name The name of the item.
     * @param price The unit price of the item.
     * @param quantity The number of items.
     * @throws IllegalArgumentException if price or quantity is negative.
     */
    public Item {
        if (name == null) name = "Unnamed";
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be null or negative");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
    }
}
