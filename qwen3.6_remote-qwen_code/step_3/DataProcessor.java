import java.math.BigDecimal;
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
 * item is returned as a typed {@link ProcessedItem} DTO rather than a raw map.</p>
 *
 * <p>The expensive-category threshold is configurable via the PriceCalculator
 * constructor. Items with a total exceeding the threshold are categorized as
 * "expensive", others as "cheap".</p>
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
     * @return a list of processed items, each with name, total, and category
     * @throws NullPointerException if data is null
     */
    public List<ProcessedItem> processData(List<Map<String, Object>> data, Map<String, Object> options) {
        Objects.requireNonNull(data, "Data list cannot be null");

        Map<String, Object> effectiveOptions = (options != null) ? options : new HashMap<>();
        BigDecimal discount = dataValidator.extractDiscount(effectiveOptions);

        List<ProcessedItem> result = new ArrayList<>();

        for (Map<String, Object> item : data) {
            if (item == null || !dataValidator.hasRequiredFields(item)) {
                logger.warning("Skipping null or invalid item: " + item);
                continue;
            }

            try {
                String name = dataValidator.extractName(item);
                BigDecimal price = dataValidator.extractPrice(item);
                int quantity = dataValidator.extractQuantity(item);

                BigDecimal total = priceCalculator.calculateTotal(price, quantity, discount);
                String category = priceCalculator.categorize(total);

                result.add(new ProcessedItem(name, total, category));

            } catch (DataProcessingException | IllegalArgumentException e) {
                logger.log(Level.WARNING, "Error processing item: " + item, e);
                // Continue processing other items instead of failing the entire batch
            }
        }

        return result;
    }
}
