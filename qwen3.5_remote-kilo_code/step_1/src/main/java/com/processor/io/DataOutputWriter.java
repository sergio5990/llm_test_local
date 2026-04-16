package com.processor.io;

import com.processor.model.ProcessedItem;

import java.util.List;
import java.util.logging.Logger;

/**
 * Responsible for writing processed data items to output.
 * This class handles formatting and output of processed results.
 */
public class DataOutputWriter {

    private static final Logger LOGGER = Logger.getLogger(DataOutputWriter.class.getName());

    /**
     * Writes a list of processed items to the standard output.
     *
     * @param items the list of processed items to write
     * @throws IllegalArgumentException if items is null
     */
    public void write(List<ProcessedItem> items) {
        if (items == null) {
            throw new IllegalArgumentException("Processed items list cannot be null");
        }

        LOGGER.info("Writing " + items.size() + " processed items to output");
        for (ProcessedItem item : items) {
            System.out.println(item);
        }
    }

    /**
     * Writes a single processed item to the standard output.
     *
     * @param item the processed item to write
     * @throws IllegalArgumentException if item is null
     */
    public void write(ProcessedItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Processed item cannot be null");
        }

        LOGGER.info("Writing processed item: " + item.getName());
        System.out.println(item);
    }
}
