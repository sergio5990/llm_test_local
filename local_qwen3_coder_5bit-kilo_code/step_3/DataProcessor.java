import java.math.BigDecimal;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Main class for processing data with various operations.
 * This class handles the overall workflow of data processing including
 * validation, calculation and result generation.
 */
public class DataProcessor {
    private static final Logger logger = Logger.getLogger(DataProcessor.class.getName());
    
    private final DataCalculator dataCalculator;
    private final DataValidator dataValidator;
    
    /**
     * Constructs a new DataProcessor with the specified calculator and validator.
     * 
     * @param dataCalculator The calculator to use for calculations
     * @param dataValidator The validator to use for validation
     */
    public DataProcessor(DataCalculator dataCalculator, DataValidator dataValidator) {
        this.dataCalculator = dataCalculator;
        this.dataValidator = dataValidator;
    }
    
    /**
     * Processes the input data according to provided options.
     * 
     * @param data List of maps containing item information
     * @param options Map containing processing options (e.g., discount)
     * @return List of processed items with calculated totals
     * @throws DataProcessingException if there are issues during processing
     */
    public List<ProcessedItem> processData(List<Map<String, Object>> data, Map<String, Object> options) 
            throws DataProcessingException {
        try {
            // Validate input data
            dataValidator.validateData(data);
            
            // Validate and process each item
            List<ProcessedItem> result = new ArrayList<>();
            
            for (Map<String, Object> item : data) {
                try {
                    ProcessedItem processedItem = processSingleItem(item, options);
                    if (processedItem != null) {
                        result.add(processedItem);
                    }
                } catch (DataValidationException e) {
                    logger.log(Level.WARNING, "Skipping item due to validation error: {0}", item);
                } catch (Exception e) {
                    logger.log(Level.WARNING, "Skipping item due to processing error: {0}", item);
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
     * @return Processed item with calculated values
     * @throws DataValidationException if there are issues validating the item
     * @throws DataProcessingException if there are issues processing the item
     */
    private ProcessedItem processSingleItem(Map<String, Object> item, Map<String, Object> options) 
            throws DataValidationException, DataProcessingException {
        // Validate the item
        dataValidator.validateItem(item);
        
        try {
            // Extract and validate values
            Number price = dataCalculator.extractNumber(item, "price");
            Number quantity = dataCalculator.extractNumber(item, "quantity");
            
            if (price == null || quantity == null) {
                throw new DataProcessingException("Price or quantity cannot be null");
            }
            
            // Convert to BigDecimal for precise calculations
            BigDecimal priceValue = dataCalculator.toBigDecimal(price);
            int quantityValue = quantity.intValue();
            
            // Calculate discount
            BigDecimal discount = BigDecimal.ZERO;
            if (options != null && options.containsKey("discount")) {
                Number discountValue = (Number) options.get("discount");
                if (discountValue != null) {
                    discount = dataCalculator.toBigDecimal(discountValue);
                    dataValidator.validateDiscount(discount.doubleValue());
                }
            }
            
            // Calculate total using calculator
            BigDecimal total = dataCalculator.calculateTotal(priceValue, quantityValue, discount);
            
            // Determine expensive threshold
            BigDecimal expensiveThreshold = BigDecimal.valueOf(100);  // Default value
            if (options != null && options.containsKey("expensiveThreshold")) {
                Number thresholdValue = (Number) options.get("expensiveThreshold");
                if (thresholdValue != null) {
                    expensiveThreshold = dataCalculator.toBigDecimal(thresholdValue);
                }
            }
            
            // Assign category based on total using calculator
            Category category = dataCalculator.determineCategory(total, expensiveThreshold);
            
            return new ProcessedItem(
                (String) item.getOrDefault("name", "Unnamed"), 
                total, 
                category
            );
        } catch (ClassCastException e) {
            throw new DataProcessingException("Invalid data type in item: " + item, e);
        } catch (IllegalArgumentException e) {
            throw new DataProcessingException("Invalid data values in item: " + item, e);
        }
    }
}

/**
 * Custom exception class for data processing errors.
 */
class DataProcessingException extends RuntimeException {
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