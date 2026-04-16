import java.math.BigDecimal;
import java.util.*;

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
        BigDecimal price = getBigDecimalValue(item, "price");
        int quantity = getIntValue(item, "quantity");

        return new ProductItem(name, price, quantity);
    }

    private String getStringValue(Map<String, Object> item, String key, String defaultValue) {
        Object value = item.get(key);
        return (value instanceof String) ? (String) value : defaultValue;
    }

    private BigDecimal getBigDecimalValue(Map<String, Object> item, String key) {
        Object value = item.get(key);
        if (value == null) {
            throw new InvalidDataException("Missing required field: " + key);
        }
        try {
            return new BigDecimal(value.toString());
        } catch (NumberFormatException e) {
            throw new InvalidDataException("Invalid numeric format for field: " + key);
        }
    }

    private int getIntValue(Map<String, Object> item, String key) {
        Object value = item.get(key);
        if (!(value instanceof Number)) {
            throw new InvalidDataException("Missing or invalid numeric field: " + key);
        }
        return ((Number) value).intValue();
    }
}

/**
 * Exception thrown when data parsing fails due to invalid or missing required fields.
 */
class InvalidDataException extends RuntimeException {
    public InvalidDataException(String message) {
        super(message);
    }
}
