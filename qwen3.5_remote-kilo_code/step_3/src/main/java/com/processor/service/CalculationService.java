package com.processor.service;

import com.processor.model.DataItem;
import com.processor.model.ItemCategory;
import com.processor.model.ProcessedItem;
import com.processor.model.ProcessingOptions;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Service class responsible for performing business calculations on data items.
 * This class handles price calculations including discount applications and category classification.
 */
public class CalculationService {

    private static final BigDecimal DEFAULT_CATEGORY_THRESHOLD = new BigDecimal("100.00");

    private final BigDecimal categoryThreshold;

    /**
     * Constructs a new CalculationService with the default category threshold (100.00).
     */
    public CalculationService() {
        this(DEFAULT_CATEGORY_THRESHOLD);
    }

    /**
     * Constructs a new CalculationService with the specified category threshold.
     *
     * @param categoryThreshold the threshold value for categorizing items as expensive or cheap
     * @throws IllegalArgumentException if threshold is null
     */
    public CalculationService(BigDecimal categoryThreshold) {
        if (categoryThreshold == null) {
            throw new IllegalArgumentException("Category threshold cannot be null");
        }
        this.categoryThreshold = categoryThreshold.setScale(2, BigDecimal.ROUND_HALF_UP);
    }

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

        BigDecimal total = item.getPrice()
                .multiply(BigDecimal.valueOf(item.getQuantity()))
                .multiply(options.getMultiplier());
        ItemCategory category = categorizeByTotal(total);

        return new ProcessedItem(item.getName(), total, category);
    }

    /**
     * Determines the category based on the total value.
     * Items with total above the threshold are classified as "expensive", otherwise "cheap".
     *
     * @param total the total value to categorize
     * @return the category enum (EXPENSIVE or CHEAP)
     */
    private ItemCategory categorizeByTotal(BigDecimal total) {
        Objects.requireNonNull(total, "Total cannot be null");
        return total.compareTo(categoryThreshold) > 0 ? ItemCategory.EXPENSIVE : ItemCategory.CHEAP;
    }

    /**
     * Returns the category threshold used for classification.
     *
     * @return the category threshold
     */
    public BigDecimal getCategoryThreshold() {
        return categoryThreshold;
    }
}
