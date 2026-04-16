package com.processor.model;

/**
 * Represents a data item with name, price, and quantity attributes.
 * This class provides type-safe access to item properties.
 */
public class DataItem {

    private final String name;
    private final double price;
    private final int quantity;

    /**
     * Constructs a new DataItem with the specified attributes.
     *
     * @param name the name of the item
     * @param price the price of the item (must be non-negative)
     * @param quantity the quantity of the item (must be non-negative)
     * @throws IllegalArgumentException if price or quantity is negative
     */
    public DataItem(String name, double price, int quantity) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative: " + quantity);
        }
        this.name = name != null ? name : "Unnamed";
        this.price = price;
        this.quantity = quantity;
    }

    /**
     * Returns the name of the item.
     *
     * @return the item name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the price of the item.
     *
     * @return the item price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Returns the quantity of the item.
     *
     * @return the item quantity
     */
    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "DataItem{name='" + name + "', price=" + price + ", quantity=" + quantity + "}";
    }
}
