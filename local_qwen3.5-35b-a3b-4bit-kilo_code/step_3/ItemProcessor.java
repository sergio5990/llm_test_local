import java.math.BigDecimal;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Handles the calculation of item totals and categorization.
 */
public class ItemProcessor {

    private static final Logger logger = Logger.getLogger(ItemProcessor.class.getName());

    /**
     * Calculates the total price for an item after applying discount.
     *
     * @param item       the source item (must not be null)
     * @param options    the processing options containing discount rate and threshold; if null, uses 0.0 discount
     * @return a new ProcessedItem with calculated total and category
     * @throws IllegalArgumentException if item is null or has invalid data
     */
    public ProcessedItem process(Item item, ProcessingOptions options) {
        Objects.requireNonNull(item, "Item cannot be null");

        BigDecimal subtotal = item.getSubtotal();
        BigDecimal discountRate = (options != null) ? options.getDiscount() : java.math.BigDecimal.ZERO;
        BigDecimal total = (options != null) ? options.applyDiscount(subtotal) : subtotal;

        Category category = (options != null) ? options.determineCategory(total) : Category.CHEAP;

        return new ProcessedItem(item.name(), total, category);
    }

    /**
     * Converts a Map to an Item, handling missing fields.
     *
     * @param map the source map; if null or missing required fields, returns null
     * @return an Item instance, or null if conversion fails
     */
    public Item convertToItem(java.util.Map<String, Object> map) {
        if (map == null || !map.containsKey("price") || !map.containsKey("quantity")) {
            return null;
        }

        try {
            return Item.fromMap(map);
        } catch (IllegalArgumentException e) {
            logger.log(Level.WARNING, "Failed to convert map to Item: {0}", e.getMessage());
            return null;
        }
    }
}
