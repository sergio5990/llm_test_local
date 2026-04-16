import java.util.List;
import java.util.Map;

/**
 * Utility class for validating data before processing.
 * This class handles all validation logic to ensure data integrity
 * before performing any operations on it.
 */
public class DataValidator {
    
    /**
     * Validates that the required fields are present in an item and are valid numbers.
     * 
     * @param item The map containing item data to validate
     * @throws DataValidationException if required fields are missing or invalid
     */
    public static void validateItem(Map<String, Object> item) throws DataValidationException {
        if (item == null) {
            throw new DataValidationException("Item cannot be null");
        }
        
        if (!item.containsKey("price") || !item.containsKey("quantity")) {
            throw new DataValidationException("Item missing required fields: price or quantity");
        }
        
        // Validate that price is a number
        Object priceObj = item.get("price");
        if (priceObj == null || !(priceObj instanceof Number)) {
            throw new DataValidationException("Price must be a valid number");
        }
        
        // Validate that quantity is a number
        Object quantityObj = item.get("quantity");
        if (quantityObj == null || !(quantityObj instanceof Number)) {
            throw new DataValidationException("Quantity must be a valid number");
        }
    }
    
    /**
     * Validates that the input data list is not null.
     * 
     * @param data The list of items to validate
     * @throws DataValidationException if the data is null
     */
    public static void validateData(List<Map<String, Object>> data) throws DataValidationException {
        if (data == null) {
            throw new DataValidationException("Input data cannot be null");
        }
    }
    
    /**
     * Validates that discount value is within acceptable range.
     * 
     * @param discount The discount value to validate
     * @throws DataValidationException if discount is invalid
     */
    public static void validateDiscount(double discount) throws DataValidationException {
        if (discount < 0 || discount > 1) {
            throw new DataValidationException("Discount must be between 0 and 1");
        }
    }
}

/**
 * Custom exception class for data validation errors.
 */
class DataValidationException extends Exception {
    /**
     * Constructs a new exception with the specified detail message.
     * 
     * @param message The detail message
     */
    public DataValidationException(String message) {
        super(message);
    }
    
    /**
     * Constructs a new exception with the specified detail message and cause.
     * 
     * @param message The detail message
     * @param cause The cause of the exception
     */
    public DataValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}