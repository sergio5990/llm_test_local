package com.processor;

import com.processor.exception.DataProcessingException;
import com.processor.service.DataProcessorService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Main application class for the data processor.
 * This class demonstrates the usage of the refactored data processing system.
 */
public class DataProcessorApplication {

    private static final Logger LOGGER = Logger.getLogger(DataProcessorApplication.class.getName());

    /**
     * Main entry point for the data processor application.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        DataProcessorApplication app = new DataProcessorApplication();
        app.run();
    }

    /**
     * Runs the data processor application with sample data.
     */
    public void run() {
        LOGGER.info("Starting Data Processor Application");

        DataProcessorService processor = new DataProcessorService();
        List<Map<String, Object>> data = createSampleData();
        Map<String, Object> options = createSampleOptions();

        try {
            processor.processAndOutput(data, options);
            LOGGER.info("Data processing completed successfully");
        } catch (DataProcessingException e) {
            LOGGER.log(Level.SEVERE, "Data processing failed: " + e.getMessage(), e);
            System.err.println("Error processing data: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            LOGGER.log(Level.SEVERE, "Invalid argument: " + e.getMessage(), e);
            System.err.println("Invalid configuration: " + e.getMessage());
        }
    }

    /**
     * Creates sample data for demonstration purposes.
     *
     * @return a list of sample data maps
     */
    private List<Map<String, Object>> createSampleData() {
        List<Map<String, Object>> data = new ArrayList<>();

        // Item 1: Laptop
        Map<String, Object> item1 = new HashMap<>();
        item1.put("name", "Laptop");
        item1.put("price", 1000);
        item1.put("quantity", 1);
        data.add(item1);

        // Item 2: Mouse
        Map<String, Object> item2 = new HashMap<>();
        item2.put("name", "Mouse");
        item2.put("price", 25);
        item2.put("quantity", 2);
        data.add(item2);

        // Item 3: Unnamed item (tests default name handling)
        Map<String, Object> item3 = new HashMap<>();
        item3.put("price", 50);
        item3.put("quantity", 3);
        data.add(item3);

        // Item 4: Keyboard
        Map<String, Object> item4 = new HashMap<>();
        item4.put("name", "Keyboard");
        item4.put("price", 80);
        item4.put("quantity", 1);
        data.add(item4);

        return data;
    }

    /**
     * Creates sample options for demonstration purposes.
     *
     * @return a map of sample processing options
     */
    private Map<String, Object> createSampleOptions() {
        Map<String, Object> options = new HashMap<>();
        options.put("discount", 0.1); // 10% discount
        return options;
    }
}
