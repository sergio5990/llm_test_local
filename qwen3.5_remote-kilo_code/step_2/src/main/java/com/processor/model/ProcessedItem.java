package com.processor.model;

/**
 * Represents a processed data item with name, total value, and category.
 * This class is immutable and provides type-safe access to processed item properties.
 */
public class ProcessedItem {

    private final String name;
    private final double total;
    private final String category;

    /**
     * Constructs a new ProcessedItem with the specified attributes.
     *
     * @param name the name of the item
     * @param total the calculated total value
     * @param category the category classification (e.g., "expensive" or "cheap")
     * @throws IllegalArgumentException if name is null or total is negative
     */
    public ProcessedItem(String name, double total, String category) {
        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }
        if (total < 0) {
            throw new IllegalArgumentException("Total cannot be negative: " + total);
        }
        this.name = name;
        this.total = total;
        this.category = category != null ? category : "unknown";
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
    public double getTotal() {
        return total;
    }

    /**
     * Returns the category classification of the processed item.
     *
     * @return the category
     */
    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "ProcessedItem{name='" + name + "', total=" + total + ", category='" + category + "'}";
    }
}
