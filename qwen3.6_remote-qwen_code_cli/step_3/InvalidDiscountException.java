/**
 * Thrown when a discount value is outside the valid range.
 *
 * <p>A valid discount must be between 0.0 (no discount) and 1.0 (100 % off).
 * This exception prevents erroneous calculations.</p>
 */
public class InvalidDiscountException extends IllegalArgumentException {

    /**
     * Constructs an {@code InvalidDiscountException} with the specified detail message.
     *
     * @param message the detail message
     */
    public InvalidDiscountException(String message) {
        super(message);
    }
}
