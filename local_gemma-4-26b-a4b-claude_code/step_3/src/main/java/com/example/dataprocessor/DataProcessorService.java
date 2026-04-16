package com.example.dataprocessor;

import java.math.BigDecimal;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service that orchestrates the data processing workflow.
 */
public class DataProcessorService {
    private static final Logger LOGGER = Logger.getLogger(DataProcessorService.class.getName());
    private final PricingCalculator calculator;

    /**
     * Constructs a DataProcessorService with a given calculator.
     *
     * @param calculator The pricing calculator to use.
     */
    public DataProcessorService(PricingCalculator calculator) {
        this.calculator = Objects.requireNonNull(calculator);
    }

    /**
     * Processes a list of raw data maps into a list of {@link ProcessedItem} objects.
     * This method follows a "continue on error" strategy, logging errors for individual
     * items but continuing to process the rest of the list.
     *
     * @param rawData A list of maps containing item details (name, price, quantity).
     * @param options A map containing processing options (e.g., "discount").
     * @return A list of successfully processed items.
     * @throws DataProcessingException if the input data itself is invalid (e.g., null).
     */
    public List<ProcessedItem> processData(List<Map<String, Object>> rawData, Map<String, Object> options) {
        if (rawData == null) {
            throw new DataProcessingException("Input data cannot be null");
        }

        Map<String, Object> safeOptions = options != null ? options : Collections.emptyMap();
        BigDecimal discount = getDiscount(safeOptions);

        // Extract configurable threshold from options
        BigDecimal threshold = BigDecimal.valueOf(100.0); // Default
        Object thresholdObj = safeOptions.get("expensiveThreshold");
        if (thresholdObj instanceof Number) {
            threshold = new BigDecimal(thresholdObj.toString());
        }

        List<ProcessedItem> results = new ArrayList<>();

        for (int i = 0; i < rawData.size(); i++) {
            Map<String, Object> itemMap = rawData.get(i);

            if (itemMap == null) {
                LOGGER.log(Level.WARNING, "Skipping null item at index {0}", i);
                continue;
            }

            try {
                Item item = parseItem(itemMap);
                BigDecimal total = calculator.calculateTotal(item, discount);
                Category category = calculator.determineCategory(total, threshold);
                results.add(new ProcessedItem(item.name(), total, category));
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Error processing item at index {0}: {1}", new Object[]{i, e.getMessage()});
                // We continue the loop instead of throwing to allow other items to be processed
            }
        }

        return results;
    }

    private Item parseItem(Map<String, Object> map) {
        if (!map.containsKey("price") || !map.containsKey("quantity")) {
            throw new IllegalArgumentException("Missing required fields: price or quantity");
        }

        try {
            Object nameObj = map.getOrDefault("name", "Unnamed");
            String name = (nameObj instanceof String) ? (String) nameObj : String.valueOf(nameObj);

            Object priceObj = map.get("price");
            if (!(priceObj instanceof Number)) {
                throw new IllegalArgumentException("Price must be a number");
            }
            BigDecimal price = new BigDecimal(priceObj.toString());

            Object qtyObj = map.get("quantity");
            if (!(qtyObj instanceof Number)) {
                throw new IllegalArgumentException("Quantity must be a number");
            }
            int quantity = ((Number) qtyObj).intValue();

            return new Item(name, price, quantity);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid data types for item fields", e);
        }
    }

    private BigDecimal getDiscount(Map<String, Object> options) {
        Object discountObj = options.get("discount");
        if (discountObj instanceof Number) {
            return new BigDecimal(discountObj.toString());
        }
        return BigDecimal.ZERO;
    }
}
