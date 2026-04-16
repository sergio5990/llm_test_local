import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Processes a list of data items by validating, calculating, and transforming them.
 * 
 * <p>This class orchestrates the data processing pipeline by delegating validation
 * to {@link DataValidator} and calculations to {@link PriceCalculator}. Each processed
 * item contains a name, total, and category.</p>
 * 
 * <p>Example output item:
 * <pre>
 * {
 *   "name": "Laptop",
 *   "total": 900.0,
 *   "category": "expensive"
 * }
 * </pre>
 * </p>
 */
public class DataProcessor {

    private static final Logger logger = Logger.getLogger(DataProcessor.class.getName());

    private final DataValidator dataValidator;
    private final PriceCalculator priceCalculator;

    /**
     * Constructs a DataProcessor with default validator and calculator instances.
     */
    public DataProcessor() {
        this(new DataValidator(), new PriceCalculator());
    }

    /**
     * Constructs a DataProcessor with the specified validator and calculator.
     *
     * @param dataValidator the validator to use for input data
     * @param priceCalculator the calculator to use for price computations
     * @throws NullPointerException if either parameter is null
     */
    public DataProcessor(DataValidator dataValidator, PriceCalculator priceCalculator) {
        this.dataValidator = Objects.requireNonNull(dataValidator, "DataValidator cannot be null");
        this.priceCalculator = Objects.requireNonNull(priceCalculator, "PriceCalculator cannot be null");
    }

    /**
     * Processes a list of data items, applying validation, calculation, and categorization.
     * 
     * <p>Each item must contain "price" and "quantity" fields. Items missing these
     * fields are logged and skipped. The options map may contain a "discount" field.</p>
     *
     * @param data the list of data items to process
     * @param options optional configuration map (may contain "discount")
     * @return a list of processed items, each containing "name", "total", and "category"
     * @throws NullPointerException if data is null
     * @throws DataProcessingException if an item fails validation unexpectedly
     */
    public List<Map<String, Object>> processData(List<Map<String, Object>> data, Map<String, Object> options) {
        Objects.requireNonNull(data, "Data list cannot be null");

        Map<String, Object> effectiveOptions = (options != null) ? options : new HashMap<>();
        Double discount = dataValidator.extractDiscount(effectiveOptions);

        List<Map<String, Object>> result = new ArrayList<>();

        for (Map<String, Object> item : data) {
            if (item == null || !dataValidator.hasRequiredFields(item)) {
                logger.warning("Skipping null or invalid item: " + item);
                continue;
            }

            try {
                String name = dataValidator.extractName(item);
                double price = dataValidator.extractPrice(item);
                int quantity = dataValidator.extractQuantity(item);

                double total = priceCalculator.calculateTotal(price, quantity, discount);
                String category = priceCalculator.categorize(total);

                Map<String, Object> processedItem = new HashMap<>();
                processedItem.put("name", name);
                processedItem.put("total", total);
                processedItem.put("category", category);
                result.add(processedItem);

            } catch (DataProcessingException | IllegalArgumentException e) {
                logger.log(Level.WARNING, "Error processing item: " + item, e);
                // Continue processing other items instead of failing the entire batch
            }
        }

        return result;
    }
}
