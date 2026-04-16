import java.util.Map;

/**
 * Validates data items before processing.
 * <p>
 * Ensures that required fields are present and of the correct type,
 * throwing a {@link ProcessorException} if validation fails.
 * </p>
 */
public class DataValidator {

    /**
     * Validates the given item.
     * @param item the item to validate, must not be null
     * @throws ProcessorException if the item is missing required fields
     *         or if the field types are incorrect
     */
    public static void validate(Map<String, Object> item) throws ProcessorException {
        if (item == null) {
            throw new ProcessorException("Item cannot be null.");
        }
        if (!item.containsKey("price")) {
            throw new ProcessorException("Item is missing the required field 'price'.");
        }
        if (!item.containsKey("quantity")) {
            throw new ProcessorException("Item is missing the required field 'quantity'.");
        }
        Object priceObj = item.get("price");
        Object quantityObj = item.get("quantity");
        if (!(priceObj instanceof Number)) {
            throw new ProcessorException("Field 'price' must be a numeric type.");
        }
        if (!(quantityObj instanceof Number)) {
            throw new ProcessorException("Field 'quantity' must be a numeric type.");
        }
    }
}