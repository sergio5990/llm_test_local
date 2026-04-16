import java.util.*;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Main class for processing data with various operations.
 * This class handles the overall workflow of data processing including
 * validation, calculation and result generation.
 */
public class DataProcessor {
    private static final Logger logger = Logger.getLogger(DataProcessor.class.getName());
    
    /**
     * Processes the input data according to provided options.
     * 
     * @param data List of maps containing item information
     * @param options Map containing processing options (e.g., discount)
     * @return List of processed items with calculated totals
     * @throws DataProcessingException if there are issues during processing
     */
    public List<Map<String, Object>> processData(List<Map<String, Object>> data, Map<String, Object> options) 
            throws DataProcessingException {
        try {
            // Validate input data
            DataValidator.validateData(data);
            
            // Validate and process each item
            List<Map<String, Object>> result = new ArrayList<>();
            
            for (Map<String, Object> item : data) {
                try {
                    Map<String, Object> processedItem = processSingleItem(item, options);
                    if (processedItem != null) {
                        result.add(processedItem);
                    }
                } catch (DataValidationException e) {
                    logger.log(Level.WARNING, "Skipping item due to validation error: " + item, e);
                } catch (Exception e) {
                    logger.log(Level.WARNING, "Skipping item due to processing error: " + item, e);
                }
            }
            
            return result;
        } catch (DataValidationException e) {
            throw new DataProcessingException("Error during data validation", e);
        } catch (Exception e) {
            throw new DataProcessingException("Error during data processing", e);
        }
    }
    
    /**
     * Processes a single item by calculating total and assigning category.
     * 
     * @param item Map containing item information
     * @param options Map containing processing options (e.g., discount)
     * @return Processed item map with calculated values
     * @throws DataValidationException if there are issues validating the item
     * @throws DataProcessingException if there are issues processing the item
     */
    private Map<String, Object> processSingleItem(Map<String, Object> item, Map<String, Object> options) 
            throws DataValidationException, DataProcessingException {
        // Validate the item
        DataValidator.validateItem(item);
        
        try {
            // Extract and validate values
            Number price = DataCalculator.extractNumber(item, "price");
            Number quantity = DataCalculator.extractNumber(item, "quantity");
            
            if (price == null || quantity == null) {
                throw new DataProcessingException("Price or quantity cannot be null");
            }
            
            double priceValue = price.doubleValue();
            int quantityValue = quantity.intValue();
            
            // Calculate discount
            double discount = 0.0;
            if (options != null && options.containsKey("discount")) {
                Number discountValue = (Number) options.get("discount");
                if (discountValue != null) {
                    discount = discountValue.doubleValue();
                    DataValidator.validateDiscount(discount);
                }
            }
            
            // Calculate total using calculator
            double total = DataCalculator.calculateTotal(priceValue, quantityValue, discount);
            
            // Create processed item
            Map<String, Object> processedItem = new HashMap<>();
            processedItem.put("name", item.getOrDefault("name", "Unnamed"));
            processedItem.put("total", total);
            
            // Assign category based on total using calculator
            processedItem.put("category", DataCalculator.determineCategory(total));
            
            return processedItem;
        } catch (ClassCastException e) {
            throw new DataProcessingException("Invalid data type in item: " + item, e);
        } catch (IllegalArgumentException e) {
            throw new DataProcessingException("Invalid data values in item: " + item, e);
        }
    }
    
    /**
     * Main method for testing the data processor functionality.
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        DataProcessor processor = new DataProcessor();
        List<Map<String, Object>> data = new ArrayList<>();
        
        Map<String, Object> item1 = new HashMap<>();
        item1.put("name", "Laptop");
        item1.put("price", 1000);
        item1.put("quantity", 1);
        data.add(item1);
        
        Map<String, Object> item2 = new HashMap<>();
        item2.put("name", "Mouse");
        item2.put("price", 25);
        item2.put("quantity", 2);
        data.add(item2);
        
        Map<String, Object> item3 = new HashMap<>();
        item3.put("price", 50);
        item3.put("quantity", 3);
        data.add(item3);
        
        Map<String, Object> item4 = new HashMap<>();
        item4.put("name", "Keyboard");
        item4.put("price", 80);
        item4.put("quantity", 1);
        data.add(item4);
        
        Map<String, Object> options = new HashMap<>();
        options.put("discount", 0.1);
        
        try {
            List<Map<String, Object>> result = processor.processData(data, options);
            System.out.println(result);
        } catch (DataProcessingException e) {
            System.err.println("Error processing data: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

/**
 * Custom exception class for data processing errors.
 */
class DataProcessingException extends Exception {
    /**
     * Constructs a new exception with the specified detail message.
     * 
     * @param message The detail message
     */
    public DataProcessingException(String message) {
        super(message);
    }
    
    /**
     * Constructs a new exception with the specified detail message and cause.
     * 
     * @param message The detail message
     * @param cause The cause of the exception
     */
    public DataProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}