/**
 * Exception thrown when data validation fails during processing.
 */
public class DataProcessingException extends RuntimeException {

    /**
     * Constructs a new exception with the specified detail message.
     *
     * @param message the detail message
     */
    public DataProcessingException(String message) {
        super(message);
    }

    /**
     * Constructs a new exception with the specified detail message and cause.
     *
     * @param message the detail message
     * @param cause the cause of this exception
     */
    public DataProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}
