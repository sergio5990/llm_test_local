import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * DataProcessor is responsible for processing data items and calculating totals
 * with optional discounts. It handles data validation, calculation logic,
 * and result formatting.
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
        
        List<Map<String, Object>> result = new ArrayList<>();
        
        for (Map<String, Object> item : data) {
            try {
                if (item == null) {
                    logger.warning("Skipping null item");
                    continue;
                }
                
                if (item.containsKey("price") && item.containsKey("quantity")) {
                    double price = ((Number) item.get("price")).doubleValue();
                    int quantity = ((Number) item.get("quantity")).intValue();
                    
                    // Validate price and quantity
                    if (price < 0 || quantity < 0) {
                        logger.warning("Skipping item with negative price or quantity: " + item);
                        continue;
                    }
                    
                    double discount = options.containsKey("discount") ? 
                        ((Number) options.get("discount")).doubleValue() : 0.0;
                    
                    // Validate discount
                    if (discount < 0 || discount > 1) {
                        logger.warning("Invalid discount value: " + discount + ". Using 0.0 instead.");
                        discount = 0.0;
                    }
                    
                    double total = price * quantity * (1 - discount);
                    
                    Map<String, Object> processedItem = new HashMap<>();
                    processedItem.put("name", item.getOrDefault("name", "Unnamed"));
                    processedItem.put("total", total);
                    
                    // Categorize based on total
                    if (total > 100) {
                        processedItem.put("category", "expensive");
                    } else {
                        processedItem  .put("category", "cheap");
                    }
                    
                    result.add(processedItem);
                } else {
                    logger.warning("Skipping item due to missing required fields: " + item);
                }
            } catch (ClassCastException e) {
                logger.log(Level.WARNING, "Error processing item: " + item, e);
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Unexpected error processing item: " + item, e);
            }
        }
        
        return result;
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