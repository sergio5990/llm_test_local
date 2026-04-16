package com.processor.service;

import com.processor.model.DataItem;
import com.processor.model.ProcessedItem;
import com.processor.model.ProcessingOptions;

/**
 * Service class responsible for performing business calculations on data items.
 * This class handles price calculations including discount applications and category classification.
 */
public class CalculationService {

    private static final double CATEGORY_THRESHOLD = 100.0;
    private static final String CATEGORY_EXPENSIVE = "expensive";
    private static final String CATEGORY_CHEAP = "cheap";

    /**
     * Calculates the total value for a data item after applying the discount from options.
     *
     * @param item the data item to calculate total for
     * @param options the processing options containing discount rate
     * @return a new ProcessedItem with the calculated total and category
     * @throws IllegalArgumentException if item or options is null
     */
    public ProcessedItem calculateTotal(DataItem item, ProcessingOptions options) {
        if (item == null) {
            throw new IllegalArgumentException("DataItem cannot be null");
        }
        if (options == null) {
            throw new IllegalArgumentException("ProcessingOptions cannot be null");
        }

        double total = item.getPrice() * item.getQuantity() * options.getMultiplier();
        String category = categorizeByTotal(total);

        return new ProcessedItem(item.getName(), total, category);
    }

    /**
     * Determines the category based on the total value.
     * Items with total above the threshold are classified as "expensive", otherwise "cheap".
     *
     * @param total the total value to categorize
     * @return the category string ("expensive" or "cheap")
     */
    private String categorizeByTotal(double total) {
        return total > CATEGORY_THRESHOLD ? CATEGORY_EXPENSIVE : CATEGORY_CHEAP;
    }
}
