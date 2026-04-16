import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Orchestrates the data processing workflow by coordinating parsing, 
 * calculation, and categorization services.
 */
public class DataProcessor {
    private static final Logger LOGGER = Logger.getLogger(DataProcessor.class.getName());
    
    private final DataParser parser;
    private final PricingCalculator calculator;
    private final CategoryService categoryService;

    /**
     * Constructs a new DataProcessor with default service implementations.
     */
    public DataProcessor() {
        this.parser = new DataParser();
        this.calculator = new PricingCalculator();
        this.categoryService = new CategoryService();
    }

    /**
     * Processes a list of raw data maps into a list of processed results.
     *
     * @param data    the input list of maps containing product information
     * @param options the configuration options (e.g., "discount")
     * @return a list of {@link ProcessedResult} objects
     * @throws IllegalArgumentException if the input data is null
     */
    public List<Map<String, Object>> processData(List<Map<String, Object>> data, Map<String, Object> options) {
        if (data == null) {
            throw new IllegalArgumentException("Input data cannot be null");
        }

        final Map<String, Object> safeOptions = (options != null) ? options : Collections.emptyMap();
        double discount = getDiscountFromOptions(safeOptions);
        
        List<Map<String, Object>> result = new ArrayList<>();

        for (Map<String, Object> itemMap : data) {
            try {
                ProductItem item = parser.parseItem(itemMap);
                double total = calculator.calculateTotal(item, discount);
                String category = categoryService.determineCategory(total);

                Map<String, Object> processedItem = new HashMap<>();
                processedItem.put("name", item.getName());
                processedItem.put("total", total);
                processedItem.put("category", category);
                
                result.add(processedItem);
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Skipping item due to error: " + itemMap, e);
            }
        }

        return result;
    }

    private double getDiscountFromOptions(Map<String, Object> options) {
        Object discountObj = options.get("discount");
        if (discountObj instanceof Number) {
            return ((Number) discountObj).doubleValue();
        }
        return 0.0;
    }

    /**
     * Main method for testing the DataProcessor functionality.
     *
     * @param args command line arguments (not used)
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
