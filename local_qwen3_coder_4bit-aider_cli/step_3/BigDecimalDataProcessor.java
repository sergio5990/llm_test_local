import java.math.BigDecimal;
import java.util.*;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Main DataProcessor class that orchestrates the data processing workflow.
 * This class handles the overall flow of processing items with validation,
 * calculation, and categorization.
 */
public class BigDecimalDataProcessor {
    private static final Logger logger = Logger.getLogger(BigDecimalDataProcessor.class.getName());
    
    private final BigDecimalCalculationService calculationService;
    private final DataValidator dataValidator;
    private final BigDecimalDataCategorizer categorizer;

    /**
     * Constructs a new DataProcessor with the specified services.
     *
     * @param calculationService Service for calculating totals
     * @param dataValidator Service for validating items
     * @param categorizer Service for categorizing items
     */
    public BigDecimalDataProcessor(BigDecimalCalculationService calculationService, 
                                   DataValidator dataValidator,
                                   BigDecimalDataCategorizer categorizer) {
        this.calculationService = calculationService;
        this.dataValidator = dataValidator;
        this.categorizer = categorizer;
    }

    /**
     * Processes a list of data items by calculating totals and categorizing them.
     * 
     * @param data List of maps containing item data with possible "name", "price", and "quantity" keys
     * @param options Map containing processing options such as "discount"
     * @return List of processed items with calculated totals and categories
     * @throws IllegalArgumentException if data is null
     */
    public List<ProcessedItem> processData(List<Map<String, Object>> data, Map<String, Object> options) {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }
        
        if (options == null) {
            options = new HashMap<>();
        }
        
        try {
            List<ProcessedItem> result = new ArrayList<>();
            
            // Extract expensive threshold from options or use default (100)
            BigDecimal expensiveThreshold = BigDecimal.valueOf(100);
            if (options.containsKey("expensiveThreshold")) {
                expensiveThreshold = new BigDecimal(options.get("expensiveThreshold").toString());
            }
            
            for (Map<String, Object> item : data) {
                try {
                    // Validate the item
                    if (!dataValidator.isValidItem(item)) {
                        logger.log(Level.WARNING, "Skipping invalid item: {0}", item);
                        continue;
                    }
                    
                    // Calculate total
                    BigDecimal total = calculationService.calculateTotal(item, options);
                    
                    // Categorize the item
                    Category category = categorizer.categorize(total, expensiveThreshold);
                    
                    // Create processed item with name and total
                    String name = (String) item.getOrDefault("name", "Unnamed");
                    
                    ProcessedItem processedItem = new ProcessedItem(name, total, category);
                    result.add(processedItem);
                } catch (Exception e) {
                    logger.log(Level.WARNING, "Error processing item: {0}", item);
                }
            }
            
            return result;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error in data processing", e);
            throw new RuntimeException("Failed to process data", e);
        }
    }

    /**
     * Main method for testing the DataProcessor functionality.
     */
    public static void main(String[] args) {
        BigDecimalCalculationService calculationService = new BigDecimalCalculationService();
        DataValidator dataValidator = new DataValidator();
        BigDecimalDataCategorizer categorizer = new BigDecimalDataCategorizer();
        
        BigDecimalDataProcessor processor = new BigDecimalDataProcessor(
            calculationService, dataValidator, categorizer);
        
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
