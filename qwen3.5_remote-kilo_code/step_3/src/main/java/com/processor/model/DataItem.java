package com.processor.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Represents a data item with name, price, and quantity attributes.
 * This class provides type-safe access to item properties using BigDecimal for precise monetary values.
 */
public class DataItem {

    private final String name;
    private final BigDecimal price;
    private final int quantity;

    /**
     * Constructs a new DataItem with the specified attributes.
     *
     * @param name the name of the item
     * @param price the price of the item (must be non-negative)
     * @param quantity the quantity of the item (must be non-negative)
     * @throws IllegalArgumentException if price or quantity is negative, or price is null
     */
    public DataItem(String name, BigDecimal price, int quantity) {
        if (price == null) {
            throw new IllegalArgumentException("Price cannot be null");
        }
        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative: " + quantity);
        }
        this.name = name != null ? name : "Unnamed";
        this.price = price.setScale(2, BigDecimal.ROUND_HALF_UP);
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
    public BigDecimal getPrice() {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DataItem dataItem = (DataItem) o;
        return quantity == dataItem.quantity &&
               Objects.equals(name, dataItem.name) &&
               Objects.equals(price, dataItem.price);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, quantity);
    }
}
