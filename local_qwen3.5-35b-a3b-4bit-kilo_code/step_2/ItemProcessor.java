import java.util.Objects;

/**
 * Handles the calculation of item totals and categorization.
 */
public class ItemProcessor {

    /**
     * Threshold for categorizing items as "expensive" or "cheap".
     */
    public static final double EXPENSIVE_THRESHOLD = 100.0;

    /**
     * Calculates the total price for an item after applying discount.
     *
     * @param item       the source item (must not be null)
     * @param options    the processing options containing discount rate; if null, uses 0.0
     * @return a new ProcessedItem with calculated total and category
     * @throws IllegalArgumentException if item is null or has invalid data
     */
    public ProcessedItem process(Item item, ProcessingOptions options) {
        Objects.requireNonNull(item, "Item cannot be null");

        double subtotal = item.getSubtotal();
        double discountRate = (options != null) ? options.getDiscount() : 0.0;
        double total = subtotal * (1.0 - discountRate);

        String category = determineCategory(total);

        return new ProcessedItem(item.getName(), total, category);
    }

    /**
     * Determines the item's category based on its total price.
     *
     * @param total the calculated total price
     * @return "expensive" if total > 100, otherwise "cheap"
     */
    private String determineCategory(double total) {
        return (total > EXPENSIVE_THRESHOLD) ? "expensive" : "cheap";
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
            // Log error and return null for invalid items
            System.err.println("Failed to convert map to Item: " + e.getMessage());
            return null;
        }
    }
}
