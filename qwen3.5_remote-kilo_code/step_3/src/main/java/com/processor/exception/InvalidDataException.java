package com.processor.exception;

/**
 * Exception thrown when invalid data is encountered during processing.
 * This is a checked exception that must be handled by callers.
 */
public class InvalidDataException extends Exception {

    /**
     * Constructs a new InvalidDataException with the specified detail message.
     *
     * @param message the detail message explaining the error
     */
    public InvalidDataException(String message) {
        super(message);
    }

    /**
     * Constructs a new InvalidDataException with the specified detail message and cause.
     *
     * @param message the detail message explaining the error
     * @param cause the cause of this exception (may be null)
     */
    public InvalidDataException(String message, Throwable cause) {
        super(message, cause);
    }
}
