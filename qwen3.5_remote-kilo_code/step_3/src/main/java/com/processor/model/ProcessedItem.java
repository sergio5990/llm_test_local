package com.processor.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Represents a processed data item with name, total value, and category.
 * This class is immutable and provides type-safe access to processed item properties.
 */
public class ProcessedItem {

    private final String name;
    private final BigDecimal total;
    private final ItemCategory category;

    /**
     * Constructs a new ProcessedItem with the specified attributes.
     *
     * @param name the name of the item
     * @param total the calculated total value
     * @param category the category classification (e.g., EXPENSIVE or CHEAP)
     * @throws IllegalArgumentException if name is null, total is negative, or category is null
     */
    public ProcessedItem(String name, BigDecimal total, ItemCategory category) {
        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }
        if (total == null) {
            throw new IllegalArgumentException("Total cannot be null");
        }
        if (total.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Total cannot be negative: " + total);
        }
        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }
        this.name = name;
        this.total = total.setScale(2, BigDecimal.ROUND_HALF_UP);
        this.category = category;
    }

    /**
     * Returns the name of the processed item.
     *
     * @return the item name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the total calculated value of the processed item.
     *
     * @return the total value
     */
    public BigDecimal getTotal() {
        return total;
    }

    /**
     * Returns the category classification of the processed item.
     *
     * @return the category
     */
    public ItemCategory getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "ProcessedItem{name='" + name + "', total=" + total + ", category=" + category + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProcessedItem that = (ProcessedItem) o;
        return Objects.equals(name, that.name) &&
               Objects.equals(total, that.total) &&
               category == that.category;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, total, category);
    }
}
