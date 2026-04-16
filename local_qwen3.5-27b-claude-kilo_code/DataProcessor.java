import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Main data processing class that orchestrates the transformation of raw item data.
 * Coordinates validation, calculation, and categorization operations.
 */
public class DataProcessor {
    
    private final CalculationService calculationService;
    private final CategoryClassifier categoryClassifier;
    private final ProcessingLogger logger;
    
    /**
     * Creates a DataProcessor with default services.
     */
    public DataProcessor() {
        this.calculationService = new CalculationService();
        this.categoryClassifier = new CategoryClassifier();
        this.logger = new ProcessingLogger();
    }
    
    /**
     * Creates a DataProcessor with custom services for advanced configuration.
     *
     * @param calculationService The service to use for calculations
     * @param categoryClassifier The classifier to use for categorization
     * @param logger             The logger to use for processing logs
     */
    public DataProcessor(CalculationService calculationService, 
                        CategoryClassifier categoryClassifier,
                        ProcessingLogger logger) {
        if (calculationService == null) {
            throw new IllegalArgumentException("CalculationService cannot be null");
        }
        if (categoryClassifier == null) {
            throw new IllegalArgumentException("CategoryClassifier cannot be null");
        }
        if (logger == null) {
            throw new IllegalArgumentException("ProcessingLogger cannot be null");
        }
        this.calculationService = calculationService;
        this.categoryClassifier = categoryClassifier;
        this.logger = logger;
    }
    
    /**
     * Processes a list of items, calculating totals and assigning categories.
     * Items without "price" or "quantity" fields are skipped with a warning logged.
     *
     * @param data    A list of maps, each representing an item with "price", "quantity", and optionally "name"
     * @param options A map of processing options; currently supports "discount" (double, 0.0-1.0)
     * @return A list of processed items, each containing "name", "total", and "category"
     * @throws InvalidDataException If data is null or contains invalid values
     * @throws ProcessingException  If an unexpected error occurs during processing
     */
    public List<Map<String, Object>> processData(List<Map<String, Object>> data, Map<String, Object> options)
            throws InvalidDataException, ProcessingException {
        // Validate main input
        if (data == null) {
            throw new InvalidDataException("Input data list cannot be null");
        }
        
        // Initialize options map if null
        if (options == null) {
            options = new java.util.HashMap<>();
        }
        
        // Extract and validate discount option
        double discount = extractDiscount(options);
        
        logger.logProcessingStart(data.size());
        
        List<Map<String, Object>> result = new ArrayList<>();
        int skippedCount = 0;
        
        for (Map<String, Object> item : data) {
            try {
                ProcessedItem processed = processSingleItem(item, discount);
                result.add(processed.toMap());
            } catch (InvalidDataException e) {
                logger.logInvalidItem(item.toString(), e.getMessage());
                skippedCount++;
            } catch (Exception e) {
                logger.logInvalidItem(item.toString(), "Unexpected error: " + e.getMessage());
                skippedCount++;
            }
        }
        
        logger.logProcessingComplete(result.size(), skippedCount);
        
        return result;
    }
    
    /**
     * Extracts and validates the discount value from options map.
     *
     * @param options The options map potentially containing "discount" key
     * @return The discount value as a double between 0.0 and 1.0
     * @throws InvalidDataException If discount is invalid or out of range
     */
    private double extractDiscount(Map<String, Object> options)
            throws InvalidDataException, ProcessingException {
        if (!options.containsKey("discount")) {
            return 0.0;
        }
        
        Object discountObj = options.get("discount");
        if (discountObj == null) {
            return 0.0;
        }
        
        double discount;
        try {
            if (!(discountObj instanceof Number)) {
                throw new InvalidDataException("Discount must be a Number", "discount");
            }
            discount = ((Number) discountObj).doubleValue();
        } catch (ClassCastException e) {
            throw new ProcessingException("Failed to convert discount to Number", e);
        }
        
        if (discount < 0.0 || discount > 1.0) {
            throw new InvalidDataException("Discount must be between 0.0 and 1.0", "discount");
        }
        
        return discount;
    }
    
    /**
     * Processes a single item through the calculation and categorization pipeline.
     *
     * @param item    The raw item data map
     * @param discount The discount to apply
     * @return A ProcessedItem with calculated total and assigned category
     * @throws InvalidDataException If the item fails validation
     */
    private ProcessedItem processSingleItem(Map<String, Object> item, double discount) 
            throws InvalidDataException, ProcessingException {
        // Calculate total
        double total = calculationService.calculateTotal(item, discount);
        
        // Classify item
        String category = categoryClassifier.classify(total);
        
        // Get name with fallback to "Unnamed"
        String name = item.containsKey("name") ? 
                String.valueOf(item.get("name")) : "Unnamed";
        
        return new ProcessedItem(name, total, category);
    }
    
    /**
     * Main method demonstrating the DataProcessor functionality.
     * Creates sample data and processes it with a 10% discount.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        DataProcessor processor = new DataProcessor();
        
        List<Map<String, Object>> data = new ArrayList<>();
        
        // Item 1: Laptop - expensive item
        Map<String, Object> item1 = new java.util.HashMap<>();
        item1.put("name", "Laptop");
        item1.put("price", 1000);
        item1.put("quantity", 1);
        data.add(item1);
        
        // Item 2: Mouse - standard item
        Map<String, Object> item2 = new java.util.HashMap<>();
        item2.put("name", "Mouse");
        item2.put("price", 25);
        item2.put("quantity", 2);
        data.add(item2);
        
        // Item 3: No name - will use "Unnamed"
        Map<String, Object> item3 = new java.util.HashMap<>();
        item3.put("price", 50);
        item3.put("quantity", 3);
        data.add(item3);
        
        // Item 4: Keyboard - standard item
        Map<String, Object> item4 = new java.util.HashMap<>();
        item4.put("name", "Keyboard");
        item4.put("price", 80);
        item4.put("quantity", 1);
        data.add(item4);
        
        Map<String, Object> options = new java.util.HashMap<>();
        options.put("discount", 0.1);
        
        try {
            List<Map<String, Object>> result = processor.processData(data, options);
            
            System.out.println("Processing Results:");
            for (Map<String, Object> processedItem : result) {
                System.out.println("  " + processedItem);
            }
        } catch (InvalidDataException | ProcessingException e) {
            System.err.println("Processing error: " + e.getMessage());
        }
    }
}
