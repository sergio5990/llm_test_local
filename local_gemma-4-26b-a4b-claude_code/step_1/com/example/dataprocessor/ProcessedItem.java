package com.example.dataprocessor;

/**
 * Represents the result of processing an item, including its calculated total and category.
 */
public record ProcessedItem(String name, double total, String category) {
    /**
     * Constructs a ProcessedItem.
     *
     * @param name The name of the item.
     * @param total The calculated total price after discounts.
     * @param category The category based on the total (e.g., "expensive" or "cheap").
     */
    public ProcessedItem {
        if (name == null) name = "Unnamed";
    }
}
