import java.util.ArrayList;
import java.util.List;

/**
 * Service class for processing data items according to specified rules.
 * This class handles the core business logic of transforming input data into
 * processed results with proper validation and error handling.
 */
public class ImprovedDataProcessorService {
    
    private final ImprovedCalculationService calculationService;
    private static final double DEFAULT_DISCOUNT = 0.0;
    
    /**
     * Constructs a new DataProcessorService with the specified calculation service.
     *
     * @param calculationService The service to use for calculations
     */
    public ImprovedDataProcessorService(ImprovedCalculationService calculationService) {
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
    public List<Item> processData(List<Item> data, java.util.Map<String, Object> options) {
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null");
        }
        
        List<Item> result = new ArrayList<>();
        double discount = getDiscount(options);
        
        for (Item item : data) {
            try {
                if (item != null && isValidItem(item)) {
                    Item processedItem = processItem(item, discount);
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
    private double getDiscount(java.util.Map<String, Object> options) {
        if (options == null || !options.containsKey("discount")) {
            return DEFAULT_DISCOUNT;
        }
        
        try {
            Object discountObj = options.get("discount");
            return ((Number) discountObj).doubleValue();
        } catch (ClassCastException | NullPointerException e) {
            System.err.println("Invalid discount value, using default 0.0: " + e.getMessage());
            return DEFAULT_DISCOUNT;
        }
    }
    
    /**
     * Checks if an item contains the required fields (price and quantity).
     *
     * @param item The data item to validate
     * @return true if the item is valid, false otherwise
     */
    private boolean isValidItem(Item item) {
        return item.getPrice() >= 0 && item.getQuantity() >= 0;
    }
    
    /**
     * Processes a single data item by calculating its total and assigning category.
     *
     * @param item The data item to process
     * @param discount The discount rate to apply
     * @return A processed data item with calculated fields
     * @throws IllegalArgumentException if the item is invalid or calculation fails
     */
    private Item processItem(Item item, double discount) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        // Calculate total using BigDecimal for precision
        java.math.BigDecimal total = calculationService.calculateTotal(item, discount);
        
        // Set the calculated values on the item
        item.setTotal(total.doubleValue());
        item.setCategory(calculationService.getCategory(total));
        
        return item;
    }
}