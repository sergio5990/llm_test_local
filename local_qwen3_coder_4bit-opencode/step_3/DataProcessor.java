import java.math.BigDecimal;
import java.util.*;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Main processor class for handling data transformation operations.
 * This class orchestrates the processing of raw data into structured results
 * by delegating to specialized services.
 */
public class DataProcessor {
    private static final Logger logger = Logger.getLogger(DataProcessor.class.getName());
    
    private final CalculationService calculationService;
    private final ValidationService validationService;
    private final ResultFormatter resultFormatter;

    /**
     * Constructs a DataProcessor with default services.
     */
    public DataProcessor() {
        this.calculationService = new CalculationService();
        this.validationService = new ValidationService();
        this.resultFormatter = new ResultFormatter();
    }

    /**
     * Processes raw data into structured results with calculations.
     *
     * @param data The input data to process, where each item is a map containing
     *             product information (name, price, quantity)
     * @param options The processing options that may include discount settings
     * @return A list of processed items with calculated totals and categories
     * @throws IllegalArgumentException if data is null or contains invalid entries
     */
    public List<ProcessedItem> processData(List<Map<String, Object>> data, Map<String, Object> options) {
        if (data == null) {
            throw new IllegalArgumentException("Input data cannot be null");
        }

        List<ProcessedItem> result = new ArrayList<>();
        
        for (Map<String, Object> item : data) {
            try {
                if (!validationService.isValidItem(item)) {
                    logger.log(Level.WARNING, "Skipping invalid item: {0}", item);
                    continue;
                }
                
                BigDecimal total = calculationService.calculateTotal(item, options);
                ProcessedItem processedItem = resultFormatter.formatResult(item, total, options);
                result.add(processedItem);
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Error processing item: {0}", item);
                // Skip invalid items instead of failing the entire process
                continue;
            }
        }
        
        return result;
    }

    /**
     * Main method for testing the DataProcessor functionality.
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
        
        List<ProcessedItem> result = processor.processData(data, options);
        System.out.println(result);
    }
}