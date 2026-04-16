/**
 * Custom runtime exception thrown for unexpected errors during data processing.
 * This exception wraps underlying exceptions and provides context about the failed operation.
 */
public class ProcessingException extends RuntimeException {
    
    /**
     * Creates a new ProcessingException with the specified message.
     *
     * @param message A description of the processing error
     */
    public ProcessingException(String message) {
        super(message);
    }
    
    /**
     * Creates a new ProcessingException with the specified message and cause.
     *
     * @param message The processing error description
     * @param cause   The underlying exception that caused this error
     */
    public ProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}
