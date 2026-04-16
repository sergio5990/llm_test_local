import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service class for processing data items according to specified rules.
 * This class handles the core business logic of transforming input data into
 * processed results with proper validation and error handling.
 */
public class DataProcessorService {
    
    private final CalculationService calculationService;
    
    /**
     * Constructs a new DataProcessorService with the specified calculation service.
     *
     * @param calculationService The service to use for calculations
     */
    public DataProcessorService(CalculationService calculationService) {
        this.calculationService = calculationService;
    }
    
    /**
     * Processes a list of data items according to specified options.
     *
     * @param data The list of data items to process
     * @param options The processing options, including discount information
     * @return A list of processed data items with calculated totals and categories
     * @throws IllegalArgumentException if the input data is null
     */
    public List<Map<String, Object>> processData(List<Map<String, Object>> data, Map<String, Object> options) {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }
        
        List<Map<String, Object>> result = new ArrayList<>();
        double discount = getDiscount(options);
        
        for (Map<String, Object> item : data) {
            try {
                if (item != null && isValidItem(item)) {
                    Map<String, Object> processedItem = processItem(item, discount);
                    result.add(processedItem);
                } else {
                    // Log invalid items using System.err for error output
                    System.err.println("Skipping invalid item: " + item);
                }
            } catch (Exception e) {
                // Log the error and continue processing other items using System.err
                System.err.println("Error processing item: " + e.getMessage());
                // Optionally log stack trace for debugging
                // e.printStackTrace();
            }
        }
        
        return result;
    }
    
    /**
     * Extracts the discount value from options map.
     *
     * @param options The processing options
     * @return The discount rate (default 0.0 if not specified or invalid)
     */
    private double getDiscount(Map<String, Object> options) {
        if (options == null || !options.containsKey("discount")) {
            return 0.0;
        }
        
        try {
            Object discountObj = options.get("discount");
            return ((Number) discountObj).doubleValue();
        } catch (ClassCastException | NullPointerException e) {
            System.err.println("Invalid discount value, using default 0.0: " + e.getMessage());
            return 0.0;
        }
    }
    
    /**
     * Checks if an item contains the required fields (price and quantity).
     *
     * @param item The data item to validate
     * @return true if the item is valid, false otherwise
     */
    private boolean isValidItem(Map<String, Object> item) {
        return item.containsKey("price") && item.containsKey("quantity");
    }
    
    /**
     * Processes a single data item by calculating its total and assigning category.
     *
     * @param item The data item to process
     * @param discount The discount rate to apply
     * @return A processed data item with calculated fields
     * @throws IllegalArgumentException if the item is invalid or calculation fails
     */
    private Map<String, Object> processItem(Map<String, Object> item, double discount) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        double total = calculationService.calculateTotal(item, discount);
        String category = calculationService.getCategory(total);
        
        Map<String, Object> processedItem = new HashMap<>();
        processedItem.put("name", item.getOrDefault("name", "Unnamed"));
        processedItem.put("total", total);
        processedItem.put("category", category);
        
        return processedItem;
    }
}