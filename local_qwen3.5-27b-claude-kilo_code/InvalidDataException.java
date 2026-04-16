/**
 * Custom checked exception thrown when input data fails validation.
 * This exception indicates that the provided data is incomplete or malformed.
 */
public class InvalidDataException extends Exception {
    private final String fieldName;
    
    /**
     * Creates a new InvalidDataException with the specified message and field name.
     *
     * @param message   A description of the validation error
     * @param fieldName The name of the field that caused the validation failure
     */
    public InvalidDataException(String message, String fieldName) {
        super(message + " for field: " + fieldName);
        this.fieldName = fieldName;
    }
    
    /**
     * Creates a new InvalidDataException with the specified message.
     *
     * @param message A description of the validation error
     */
    public InvalidDataException(String message) {
        super(message);
        this.fieldName = null;
    }
    
    /**
     * Returns the name of the field that caused this exception.
     *
     * @return The field name, or null if not applicable
     */
    public String getFieldName() {
        return fieldName;
    }
}
