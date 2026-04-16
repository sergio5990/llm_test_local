import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Orchestrates the conversion of raw map-based records into typed
 * {@link ProcessedItem} instances.
 *
 * <p>This class is responsible for:
 * <ul>
 *   <li>Validating the input list and individual map records</li>
 *   <li>Parsing map entries into {@link LineItem} objects</li>
 *   <li>Delegating calculations to {@link CalculationEngine}</li>
 *   <li>Assembling {@link ProcessedItem} results</li>
 * </ul>
 *
 * <p>Items that cannot be parsed (missing required keys) are logged and
 * skipped rather than failing the entire batch.</p>
 */
public class DataProcessorService {

    private static final Logger LOGGER = Logger.getLogger(DataProcessorService.class.getName());

    private static final String KEY_PRICE = "price";
    private static final String KEY_QUANTITY = "quantity";
    private static final String KEY_NAME = "name";
    private static final String KEY_DISCOUNT = "discount";

    private final CalculationEngine calculationEngine;

    /**
     * Constructs a {@code DataProcessorService} with a default {@link CalculationEngine}.
     */
    public DataProcessorService() {
        this.calculationEngine = new CalculationEngine();
    }

    /**
     * Constructs a {@code DataProcessorService} with the supplied engine.
     *
     * @param calculationEngine the engine to use for price calculations; must not be null
     * @throws IllegalArgumentException if calculationEngine is null
     */
    public DataProcessorService(CalculationEngine calculationEngine) {
        if (calculationEngine == null) {
            throw new IllegalArgumentException("CalculationEngine must not be null");
        }
        this.calculationEngine = calculationEngine;
    }

    /**
     * Processes a list of map-based records into typed {@link ProcessedItem}s.
     *
     * <p>Each map must contain numeric values for the keys {@code "price"} and
     * {@code "quantity"}. The optional {@code "name"} key defaults to
     * {@code "Unnamed"}. The discount is read from {@code options} (default 0.0).</p>
     *
     * @param data    the list of raw item maps; must not be null
     * @param options optional configuration map; may be null (treated as empty)
     * @return a list of successfully processed items (skips invalid entries)
     * @throws IllegalArgumentException if data is null
     * @throws InvalidDiscountException if the discount value is outside [0, 1]
     */
    public List<ProcessedItem> processData(List<Map<String, Object>> data,
                                           Map<String, Object> options) {
        if (data == null) {
            throw new IllegalArgumentException("Data list must not be null");
        }
        if (options == null) {
            options = Map.of();
        }

        BigDecimal discount = parseDiscount(options);
        List<ProcessedItem> result = new ArrayList<>();

        for (Map<String, Object> item : data) {
            if (item == null) {
                LOGGER.warning("Encountered null item in data list; skipping");
                continue;
            }

            if (!hasRequiredKeys(item)) {
                LOGGER.warning(() -> "Skipping item missing required keys: " + item);
                continue;
            }

            try {
                LineItem lineItem = parseLineItem(item);
                ProcessedItem processed = processSingleItem(lineItem, discount);
                result.add(processed);
            } catch (InvalidDiscountException e) {
                // Re-throw discount validation errors — they are configuration issues,
                // not per-item failures, and must not be silently swallowed.
                throw e;
            } catch (Exception e) {
                LOGGER.log(Level.WARNING, "Failed to process item: " + item, e);
            }
        }

        return result;
    }

    /**
     * Processes a single typed {@link LineItem} into a {@link ProcessedItem}.
     *
     * @param item     the line item to process; must not be null
     * @param discount the discount factor to apply
     * @return the resulting processed item
     */
    ProcessedItem processSingleItem(LineItem item, BigDecimal discount) {
        BigDecimal total = calculationEngine.calculateTotal(item.getPrice(), item.getQuantity(), discount);
        ItemCategory category = calculationEngine.classify(total);
        return new ProcessedItem(item.getName(), total, category);
    }

    /**
     * Checks whether the map contains the two mandatory keys.
     *
     * @param item the map to check
     * @return true if both "price" and "quantity" are present
     */
    private boolean hasRequiredKeys(Map<String, Object> item) {
        return item.containsKey(KEY_PRICE) && item.containsKey(KEY_QUANTITY);
    }

    /**
     * Parses a single map entry into a {@link LineItem}.
     *
     * @param item the raw map
     * @return a typed LineItem
     * @throws ClassCastException     if price or quantity values are not numeric
     * @throws IllegalArgumentException if parsed values are invalid
     */
    private LineItem parseLineItem(Map<String, Object> item) {
        String name = (String) item.getOrDefault(KEY_NAME, "Unnamed");

        Object priceObj = item.get(KEY_PRICE);
        Object quantityObj = item.get(KEY_QUANTITY);

        if (!(priceObj instanceof Number)) {
            throw new ClassCastException("Price must be a Number, got: " +
                    (priceObj == null ? "null" : priceObj.getClass().getName()));
        }
        if (!(quantityObj instanceof Number)) {
            throw new ClassCastException("Quantity must be a Number, got: " +
                    (quantityObj == null ? "null" : quantityObj.getClass().getName()));
        }

        BigDecimal price = BigDecimal.valueOf(((Number) priceObj).doubleValue());
        int quantity = ((Number) quantityObj).intValue();

        return new LineItem(name, price, quantity);
    }

    /**
     * Reads the discount value from the options map, defaulting to 0.0.
     *
     * @param options the options map
     * @return the discount factor, or 0.0 if not present
     * @throws InvalidDiscountException if the discount value is outside [0, 1]
     */
    private BigDecimal parseDiscount(Map<String, Object> options) {
        if (!options.containsKey(KEY_DISCOUNT)) {
            return BigDecimal.ZERO;
        }
        Object discountObj = options.get(KEY_DISCOUNT);
        if (!(discountObj instanceof Number)) {
            throw new ClassCastException("Discount must be a Number, got: " +
                    (discountObj == null ? "null" : discountObj.getClass().getName()));
        }
        BigDecimal discount = BigDecimal.valueOf(((Number) discountObj).doubleValue());
        if (discount.compareTo(BigDecimal.ZERO) < 0 || discount.compareTo(BigDecimal.ONE) > 0) {
            throw new InvalidDiscountException(
                    "Discount must be between 0.0 and 1.0, got: " + discount);
        }
        return discount;
    }
}
