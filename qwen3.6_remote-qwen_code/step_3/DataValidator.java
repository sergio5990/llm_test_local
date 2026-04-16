import java.math.BigDecimal;
import java.util.Map;
import java.util.Objects;

/**
 * Validates and extracts required fields from data items.
 *
 * <p>This class ensures that each data item contains the required fields
 * (price and quantity) and safely extracts their values with proper type checking.</p>
 */
public class DataValidator {

    /**
     * Checks whether the given item contains both "price" and "quantity" fields.
     *
     * @param item the data item to validate
     * @return true if both required fields are present
     * @throws NullPointerException if item is null
     */
    public boolean hasRequiredFields(Map<String, Object> item) {
        Objects.requireNonNull(item, "Data item cannot be null");
        return item.containsKey("price") && item.containsKey("quantity");
    }

    /**
     * Safely extracts the price from a data item as a BigDecimal.
     *
     * @param item the data item containing the "price" field
     * @return the price value
     * @throws NullPointerException if item is null
     * @throws DataProcessingException if price is missing or not a valid number
     */
    public BigDecimal extractPrice(Map<String, Object> item) {
        Objects.requireNonNull(item, "Data item cannot be null");
        Object priceObj = item.get("price");
        if (priceObj == null) {
            throw new DataProcessingException("Price field is null");
        }
        if (!(priceObj instanceof Number)) {
            throw new DataProcessingException("Price is not a valid number: " + priceObj);
        }
        return BigDecimal.valueOf(((Number) priceObj).doubleValue());
    }

    /**
     * Safely extracts the quantity from a data item as an int.
     *
     * @param item the data item containing the "quantity" field
     * @return the quantity value
     * @throws NullPointerException if item is null
     * @throws DataProcessingException if quantity is missing or not a valid number
     */
    public int extractQuantity(Map<String, Object> item) {
        Objects.requireNonNull(item, "Data item cannot be null");
        Object quantityObj = item.get("quantity");
        if (quantityObj == null) {
            throw new DataProcessingException("Quantity field is null");
        }
        if (!(quantityObj instanceof Number)) {
            throw new DataProcessingException("Quantity is not a valid number: " + quantityObj);
        }
        return ((Number) quantityObj).intValue();
    }

    /**
     * Extracts the name from a data item, defaulting to "Unnamed" if not present.
     *
     * @param item the data item potentially containing a "name" field
     * @return the name value, or "Unnamed" if not specified
     * @throws NullPointerException if item is null
     */
    public String extractName(Map<String, Object> item) {
        Objects.requireNonNull(item, "Data item cannot be null");
        Object nameObj = item.get("name");
        return (nameObj != null) ? nameObj.toString() : "Unnamed";
    }

    /**
     * Extracts the discount rate from the options map as a BigDecimal.
     *
     * @param options the options map potentially containing a "discount" field
     * @return the discount rate, or BigDecimal.ZERO if not specified
     * @throws DataProcessingException if discount is present but not a valid number
     */
    public BigDecimal extractDiscount(Map<String, Object> options) {
        if (options == null || !options.containsKey("discount")) {
            return BigDecimal.ZERO;
        }
        Object discountObj = options.get("discount");
        if (discountObj == null) {
            return BigDecimal.ZERO;
        }
        if (!(discountObj instanceof Number)) {
            throw new DataProcessingException("Discount is not a valid number: " + discountObj);
        }
        return BigDecimal.valueOf(((Number) discountObj).doubleValue());
    }
}
