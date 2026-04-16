/**
 * Exception thrown when an error occurs during data processing.
 */
public class ProcessorException extends Exception {
    public ProcessorException(String message) {
        super(message);
    }

    public ProcessorException(String message, Throwable cause) {
        super(message, cause);
    }
}