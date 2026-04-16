package com.example.dataprocessor;

/**
 * Exception thrown when an error occurs during data processing.
 */
public class DataProcessingException extends RuntimeException {
    /**
     * Constructs a new DataProcessingException with the specified detail message.
     *
     * @param message The detail message.
     */
    public DataProcessingException(String message) {
        super(message);
    }

    /**
     * Constructs a new DataProcessingException with the specified detail message and cause.
     *
     * @param message The detail message.
     * @param cause The cause of the exception.
     */
    public DataProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}
