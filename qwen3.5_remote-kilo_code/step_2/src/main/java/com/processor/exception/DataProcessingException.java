package com.processor.exception;

/**
 * Exception thrown when data processing errors occur.
 * This is a checked exception that must be handled by callers.
 */
public class DataProcessingException extends Exception {

    /**
     * Constructs a new DataProcessingException with the specified detail message.
     *
     * @param message the detail message explaining the error
     */
    public DataProcessingException(String message) {
        super(message);
    }

    /**
     * Constructs a new DataProcessingException with the specified detail message and cause.
     *
     * @param message the detail message explaining the error
     * @param cause the cause of this exception (may be null)
     */
    public DataProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}
