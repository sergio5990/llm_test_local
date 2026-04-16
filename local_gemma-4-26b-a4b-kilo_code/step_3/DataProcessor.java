import java.math.BigDecimal;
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
     * Constructs a new DataProcessor with provided service implementations.
     *
     * @param parser         the data parser
     * @param calculator     the pricing calculator
     * @param categoryService the category service
     */
    public DataProcessor(DataParser parser, PricingCalculator calculator, CategoryService categoryService) {
        this.parser = parser;
        this.calculator = calculator;
        this.categoryService = categoryService;
    }

    /**
     * Processes a list of raw data maps into a list of processed results.
     *
     * @param data    the input list of maps containing product information
     * @param options the configuration options (e.g., "discount", "expensiveThreshold")
     * @return a list of {@link ProcessedResult} objects
     * @throws IllegalArgumentException if the input data is null
     */
    public List<ProcessedResult> processData(List<Map<String, Object>> data, Map<String, Object> options) {
        if (data == null) {
            throw new IllegalArgumentException("Input data cannot be null");
        }

        final Map<String, Object> safeOptions = (options != null) ? options : Collections.emptyMap();
        BigDecimal discount = getDiscountFromOptions(safeOptions);
        
        List<ProcessedResult> result = new ArrayList<>();

        for (Map<String, Object> itemMap : data) {
            try {
                ProductItem item = parser.parseItem(itemMap);
                BigDecimal total = calculator.calculateTotal(item, discount);
                Category category = categoryService.determineCategory(total);

                result.add(new ProcessedResult(item.getName(), total, category.name().toLowerCase()));
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Skipping item due to error: {0}", itemMap);
            }
        }

        return result;
    }

    private BigDecimal getDiscountFromOptions(Map<String, Object> options) {
        Object discountObj = options.get("discount");
        if (discountObj instanceof Number) {
            // Using toString() to avoid double precision issues during conversion
            return new BigDecimal(discountObj.toString());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Main method for testing the DataProcessor functionality.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        DataParser parser = new DataParser();
        PricingCalculator calculator = new PricingCalculator();
        CategoryService categoryService = new CategoryService();
        DataProcessor processor = new DataProcessor(parser, calculator, categoryService);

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
        options.put("discount", "0.1");

        List<ProcessedResult> result = processor.processData(data, options);
        for (ProcessedResult res : result) {
            System.out.println(res);
        }
    }
}
