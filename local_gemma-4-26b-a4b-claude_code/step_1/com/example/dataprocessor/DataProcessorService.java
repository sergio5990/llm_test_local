package com.example.dataprocessor;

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
     *
     * @param rawData A list of maps containing item details (name, price, quantity).
     * @param options A map containing processing options (e.g., "discount").
     * @return A list of processed items.
     * @throws DataProcessingException if required data is missing or invalid.
     */
    public List<ProcessedItem> processData(List<Map<String, Object>> rawData, Map<String, Object> options) {
        if (rawData == null) {
            throw new DataProcessingException("Input data cannot be null");
        }

        Map<String, Object> safeOptions = options != null ? options : Collections.emptyMap();
        double discount = getDiscount(safeOptions);
        List<ProcessedItem> results = new ArrayList<>();

        for (int i = 0; i < rawData.size(); i++) {
            Map<String, Object> itemMap = rawData.get(i);
            try {
                Item item = parseItem(itemMap);
                double total = calculator.calculateTotal(item, discount);
                String category = calculator.determineCategory(total);
                results.add(new ProcessedItem(item.name(), total, category));
            } catch (Exception e) {
                String errorMsg = String.format("Error processing item at index %d: %s", i, e.getMessage());
                LOGGER.log(Level.WARNING, errorMsg);
                throw new DataProcessingException(errorMsg, e);
            }
        }

        return results;
    }

    private Item parseItem(Map<String, Object> map) {
        if (!map.containsKey("price") || !map.containsKey("quantity")) {
            throw new IllegalArgumentException("Missing required fields: price or quantity");
        }

        try {
            String name = (String) map.getOrDefault("name", "Unnamed");
            double price = ((Number) map.get("price")).doubleValue();
            int quantity = ((Number) map.get("quantity")).intValue();
            return new Item(name, price, quantity);
        } catch (ClassCastException | NullPointerException e) {
            throw new IllegalArgumentException("Invalid data types for item fields", e);
        }
    }

    private double getDiscount(Map<String, Object> options) {
        Object discountObj = options.get("discount");
        if (discountObj instanceof Number) {
            return ((Number) discountObj).doubleValue();
        }
        return 0.0;
    }
}
