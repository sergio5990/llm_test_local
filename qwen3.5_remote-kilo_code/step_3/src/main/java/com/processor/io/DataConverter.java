package com.processor.io;

import com.processor.exception.InvalidDataException;
import com.processor.model.DataItem;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Utility class for converting between raw map data and typed DataItem objects.
 * This class handles validation and type conversion from generic Map structures.
 */
public class DataConverter {

    private static final Logger LOGGER = Logger.getLogger(DataConverter.class.getName());

    private static final String KEY_PRICE = "price";
    private static final String KEY_QUANTITY = "quantity";
    private static final String KEY_NAME = "name";

    /**
     * Converts a list of raw Map objects to a list of DataItem objects.
     * Items that cannot be converted are skipped (not included in the result).
     *
     * @param rawData the list of raw Map objects to convert
     * @return a list of successfully converted DataItem objects
     * @throws IllegalArgumentException if rawData is null
     */
    public List<DataItem> convertToDataItems(List<Map<String, Object>> rawData) {
        if (rawData == null) {
            throw new IllegalArgumentException("Raw data list cannot be null");
        }

        return rawData.stream()
                .map(this::convertToDataItem)
                .filter(Objects::nonNull)
                .toList();
    }

    /**
     * Converts a single Map object to a DataItem.
     *
     * @param itemMap the Map to convert
     * @return a DataItem if conversion succeeds, null if required fields are missing
     */
    private DataItem convertToDataItem(Map<String, Object> itemMap) {
        if (itemMap == null) {
            return null;
        }

        try {
            if (!hasRequiredFields(itemMap)) {
                return null;
            }

            String name = extractName(itemMap);
            BigDecimal price = extractPrice(itemMap);
            int quantity = extractQuantity(itemMap);

            return new DataItem(name, price, quantity);
        } catch (InvalidDataException e) {
            LOGGER.log(Level.WARNING, "Skipping invalid data item: " + itemMap, e);
            return null;
        }
    }

    /**
     * Checks if the map contains all required fields for conversion.
     *
     * @param itemMap the map to check
     * @return true if all required fields are present, false otherwise
     */
    private boolean hasRequiredFields(Map<String, Object> itemMap) {
        return itemMap.containsKey(KEY_PRICE) && itemMap.containsKey(KEY_QUANTITY);
    }

    /**
     * Extracts and validates the price from the map.
     * Uses BigDecimal for precise monetary values.
     *
     * @param itemMap the map containing the price
     * @return the extracted price value as BigDecimal
     * @throws InvalidDataException if price cannot be extracted or is invalid
     */
    private BigDecimal extractPrice(Map<String, Object> itemMap) throws InvalidDataException {
        Object priceObj = itemMap.get(KEY_PRICE);
        if (priceObj == null) {
            throw new InvalidDataException("Price cannot be null");
        }
        if (priceObj instanceof BigDecimal) {
            return (BigDecimal) priceObj;
        }
        if (priceObj instanceof Number) {
            // Convert from Number to BigDecimal using valueOf to preserve precision
            return new BigDecimal(priceObj.toString());
        }
        throw new InvalidDataException("Price must be a number, got: " + (priceObj != null ? priceObj.getClass() : "null"));
    }

    /**
     * Extracts and validates the quantity from the map.
     *
     * @param itemMap the map containing the quantity
     * @return the extracted quantity value
     * @throws InvalidDataException if quantity cannot be extracted or is invalid
     */
    private int extractQuantity(Map<String, Object> itemMap) throws InvalidDataException {
        Object quantityObj = itemMap.get(KEY_QUANTITY);
        if (!(quantityObj instanceof Number)) {
            throw new InvalidDataException("Quantity must be a number: " + quantityObj);
        }
        return ((Number) quantityObj).intValue();
    }

    /**
     * Extracts the name from the map, returning a default value if not present.
     *
     * @param itemMap the map containing the name
     * @return the extracted name or "Unnamed" if not present
     */
    private String extractName(Map<String, Object> itemMap) {
        Object nameObj = itemMap.get(KEY_NAME);
        if (nameObj == null) {
            return "Unnamed";
        }
        return nameObj.toString();
    }
}
