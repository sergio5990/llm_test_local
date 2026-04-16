import java.util.*;

/**
 * Exception thrown when data parsing fails due to invalid or missing required fields.
 */
class InvalidDataException extends RuntimeException {
    public InvalidDataException(String message) {
        super(message);
    }
}

/**
 * Responsible for parsing raw map data into domain models.
 */
public class DataParser {

    /**
     * Parses a single item from the provided map.
     *
     * @param item the raw map containing product information
     * @return a {@link ProductItem} representing the parsed data
     * @throws InvalidDataException if required fields are missing or have incorrect types
     */
    public ProductItem parseItem(Map<String, Object> item) {
        if (item == null) {
            throw new InvalidDataException("Item map cannot be null");
        }

        String name = getStringValue(item, "name", "Unnamed");
        double price = getDoubleValue(item, "price");
        int quantity = getIntValue(item, "quantity");

        return new ProductItem(name, price, quantity);
    }

    private String getStringValue(Map<String, Object> item, String key, String defaultValue) {
        Object value = item.get(key);
        return (value instanceof String) ? (String) value : defaultValue;
    }

    private double getDoubleValue(Map<String, Object> item, String key) {
        Object value = item.get(key);
        if (!(value instanceof Number)) {
            throw new InvalidDataException("Missing or invalid numeric field: " + key);
        }
        return ((Number) value).doubleValue();
    }

    private int getIntValue(Map<String, Object> item, String key) {
        Object value = item.get(key);
        if (!(value instanceof Number)) {
            throw new InvalidDataException("Missing or invalid numeric field: " + key);
        }
        return ((Number) value).intValue();
    }
}
