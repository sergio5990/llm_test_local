package com.processor.service;

import com.processor.exception.DataProcessingException;
import com.processor.io.DataConverter;
import com.processor.io.DataOutputWriter;
import com.processor.model.DataItem;
import com.processor.model.ProcessedItem;
import com.processor.model.ProcessingOptions;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Main service class that orchestrates the data processing workflow.
 * This class coordinates between data conversion, calculation, and output operations.
 */
public class DataProcessorService {

    private static final Logger LOGGER = Logger.getLogger(DataProcessorService.class.getName());

    private final CalculationService calculationService;
    private final DataConverter dataConverter;
    private final DataOutputWriter outputWriter;

    /**
     * Constructs a new DataProcessorService with default dependencies.
     */
    public DataProcessorService() {
        this(new CalculationService(), new DataConverter(), new DataOutputWriter());
    }

    /**
     * Constructs a new DataProcessorService with the specified dependencies.
     *
     * @param calculationService the service for performing calculations
     * @param dataConverter the converter for raw data to typed objects
     * @param outputWriter the writer for outputting processed results
     * @throws IllegalArgumentException if any dependency is null
     */
    public DataProcessorService(CalculationService calculationService,
                                 DataConverter dataConverter,
                                 DataOutputWriter outputWriter) {
        if (calculationService == null) {
            throw new IllegalArgumentException("CalculationService cannot be null");
        }
        if (dataConverter == null) {
            throw new IllegalArgumentException("DataConverter cannot be null");
        }
        if (outputWriter == null) {
            throw new IllegalArgumentException("DataOutputWriter cannot be null");
        }

        this.calculationService = calculationService;
        this.dataConverter = dataConverter;
        this.outputWriter = outputWriter;
    }

    /**
     * Processes a list of raw data maps with the given options and writes results to output.
     *
     * @param rawData the list of raw Map objects to process
     * @param optionsMap the map containing processing options (e.g., discount rate)
     * @throws DataProcessingException if processing fails due to invalid data or configuration
     * @throws IllegalArgumentException if rawData or optionsMap is null
     */
    public void processAndOutput(List<Map<String, Object>> rawData, Map<String, Object> optionsMap)
            throws DataProcessingException {
        if (rawData == null) {
            throw new IllegalArgumentException("Raw data list cannot be null");
        }
        if (optionsMap == null) {
            throw new IllegalArgumentException("Options map cannot be null");
        }

        try {
            List<ProcessedItem> processedItems = process(rawData, optionsMap);
            outputWriter.write(processedItems);
        } catch (DataProcessingException e) {
            LOGGER.log(Level.SEVERE, "Failed to process data", e);
            throw e;
        }
    }

    /**
     * Processes a list of raw data maps with the given options and returns processed items.
     *
     * @param rawData the list of raw Map objects to process
     * @param optionsMap the map containing processing options (e.g., discount rate)
     * @return a list of processed items
     * @throws DataProcessingException if processing fails due to invalid data or configuration
     * @throws IllegalArgumentException if rawData or optionsMap is null
     */
    public List<ProcessedItem> process(List<Map<String, Object>> rawData, Map<String, Object> optionsMap)
            throws DataProcessingException {
        if (rawData == null) {
            throw new IllegalArgumentException("Raw data list cannot be null");
        }
        if (optionsMap == null) {
            throw new IllegalArgumentException("Options map cannot be null");
        }

        try {
            ProcessingOptions options = createProcessingOptions(optionsMap);
            List<DataItem> dataItems = dataConverter.convertToDataItems(rawData);

            LOGGER.info("Processing " + (dataItems != null ? dataItems.size() : 0) + " data items with options: " + options);

            return dataItems.stream()
                    .map(item -> calculationService.calculateTotal(item, options))
                    .toList();
        } catch (IllegalArgumentException e) {
            throw new DataProcessingException("Invalid configuration: " + e.getMessage(), e);
        }
    }

    /**
     * Creates ProcessingOptions from a raw options map.
     *
     * @param optionsMap the map containing option values
     * @return a new ProcessingOptions instance
     * @throws DataProcessingException if discount value is invalid
     */
    private ProcessingOptions createProcessingOptions(Map<String, Object> optionsMap)
            throws DataProcessingException {
        BigDecimal discount = BigDecimal.ZERO;

        if (optionsMap.containsKey("discount")) {
            Object discountObj = optionsMap.get("discount");
            if (!(discountObj instanceof Number)) {
                throw new DataProcessingException(
                    "Discount must be a number, got: " + (discountObj != null ? discountObj.getClass() : "null")
                );
            }
            // Convert to BigDecimal using toString() to preserve precision
            discount = new BigDecimal(discountObj.toString());
        }

        try {
            return new ProcessingOptions(discount);
        } catch (IllegalArgumentException e) {
            throw new DataProcessingException("Invalid discount value: " + discount, e);
        }
    }
}
