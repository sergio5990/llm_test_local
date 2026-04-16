package com.example.dataprocessor;

/**
 * Represents an item with its pricing and quantity information.
 */
public record Item(String name, double price, int quantity) {
    /**
     * Constructs an Item.
     *
     * @param name The name of the item.
     * @param price The unit price of the item.
     * @param quantity The number of items.
     */
    public Item {
        if (name == null) name = "Unnamed";
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be negative");
    }
}
