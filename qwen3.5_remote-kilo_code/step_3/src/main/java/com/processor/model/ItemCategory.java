package com.processor.model;

/**
 * Enum representing the category classification of a processed item.
 * Categories are used to classify items based on their total value.
 */
public enum ItemCategory {
    /**
     * Item with total value above the configured threshold.
     */
    EXPENSIVE,

    /**
     * Item with total value at or below the configured threshold.
     */
    CHEAP
}
