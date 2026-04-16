import java.util.*;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Main DataProcessor class that orchestrates the data processing workflow.
 * This class handles the overall flow of processing items with validation,
 * calculation, and categorization.
 */
public class DataProcessor {
    private static final Logger logger = Logger.getLogger(DataProcessor.class.getName());

    /**
     * Processes a list of data items by calculating totals and categorizing them.
     * 
     * @param data List of maps containing item data with possible "name", "price", and "quantity" keys
     * @param options Map containing processing options such as "discount"
     * @return List of processed items with calculated totals and categories
     * @throws IllegalArgumentException if data is null
     */
    public List<Map<String, Object>> processData(List<Map<String, Object>> data, Map<String, Object> options) {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }
        
        if (options == null) {
            options = new HashMap<>();
        }
        
        try {
            DataValidator validator = new DataValidator();
            DataCalculator calculator = new DataCalculator();
            DataCategorizer categorizer = new DataCategorizer();
            
            List<Map<String, Object>> result = new ArrayList<>();
            
            for (Map<String, Object> item : data) {
                try {
                    // Validate the item
                    if (!validator.isValidItem(item)) {
                        logger.warning("Skipping invalid item: " + item);
                        continue;
                    }
                    
                    // Calculate total
                    double total = calculator.calculateTotal(item, options);
                    
                    // Create processed item with name and total
                    Map<String, Object> processedItem = new HashMap<>();
                    processedItem.put("name", item.getOrDefault("name", "Unnamed"));
                    processedItem.put("total", total);
                    
                    // Categorize the item
                    String category = categorizer.categorize(total);
                    processedItem.put("category", category);
                    
                    result.add(processedItem);
                } catch (Exception e) {
                    logger.log(Level.WARNING, "Error processing item: " + item, e);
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
        
        List<Map<String, Object>> result = processor.processData(data, options);
        System.out.println(result);
    }
}
