import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Main data processor that orchestrates item processing.
 * This class provides a clean interface for processing lists of items with optional parameters.
 */
public class DataProcessor {

    private static final Logger logger = Logger.getLogger(DataProcessor.class.getName());

    private final ItemProcessor itemProcessor;

    /**
     * Constructs a DataProcessor with default ItemProcessor.
     */
    public DataProcessor() {
        this(new ItemProcessor());
    }

    /**
     * Constructs a DataProcessor with the specified ItemProcessor.
     *
     * @param itemProcessor the processor for individual items; if null, uses default ItemProcessor
     */
    public DataProcessor(ItemProcessor itemProcessor) {
        this.itemProcessor = (itemProcessor != null) ? itemProcessor : new ItemProcessor();
    }

    /**
     * Processes a list of items according to the specified options.
     * Items missing required fields (price, quantity) are skipped and logged.
     *
     * @param data    the list of item maps to process; if null, returns empty list
     * @param options processing options (discount rate); if null, uses 0.0 discount
     * @return a list of processed items; empty if no valid items found
     */
    public List<ProcessedItem> processData(List<Map<String, Object>> data, Map<String, Object> options) {
        if (data == null || data.isEmpty()) {
            return new ArrayList<>();
        }

        List<ProcessedItem> result = new ArrayList<>();
        ProcessingOptions processingOptions = (options != null) ? ProcessingOptions.fromMap(options) : new ProcessingOptions(java.math.BigDecimal.ZERO);

        for (Map<String, Object> itemMap : data) {
            Item item = itemProcessor.convertToItem(itemMap);

            if (item == null) {
                logger.log(Level.WARNING, "Skipping item: {0}", itemMap.toString());
                continue;
            }

            ProcessedItem processed = itemProcessor.process(item, processingOptions);
            result.add(processed);
        }

        return result;
    }

    /**
     * Processes a list of items with strict validation.
     * Unlike {@link #processData(List, Map)}, this method throws an exception if any item is invalid.
     *
     * @param data    the list of item maps to process; if null, returns empty list
     * @param options processing options (discount rate); if null, uses 0.0 discount
     * @return a list of processed items; empty if no valid items found
     * @throws IllegalArgumentException if any item in the list is invalid (missing required fields)
     */
    public List<ProcessedItem> processStrict(List<Map<String, Object>> data, Map<String, Object> options) {
        if (data == null || data.isEmpty()) {
            return new ArrayList<>();
        }

        List<ProcessedItem> result = new ArrayList<>();
        ProcessingOptions processingOptions = (options != null) ? ProcessingOptions.fromMap(options) : new ProcessingOptions(java.math.BigDecimal.ZERO);

        for (int i = 0; i < data.size(); i++) {
            Map<String, Object> itemMap = data.get(i);

            if (!itemMap.containsKey("price") || !itemMap.containsKey("quantity")) {
                throw new IllegalArgumentException(
                    "Item at index " + i + " is missing required fields: " + itemMap);
            }

            Item item = Item.fromMap(itemMap);
            ProcessedItem processed = itemProcessor.process(item, processingOptions);
            result.add(processed);
        }

        return result;
    }

    /**
     * Returns the ItemProcessor instance used by this DataProcessor.
     *
     * @return the ItemProcessor
     */
    public ItemProcessor getItemProcessor() {
        return itemProcessor;
    }

    /**
     * Main method for testing the DataProcessor.
     * Demonstrates usage with sample data.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        DataProcessor processor = new DataProcessor();

        List<Map<String, Object>> data = new ArrayList<>();

        Map<String, Object> item1 = new java.util.HashMap<>();
        item1.put("name", "Laptop");
        item1.put("price", 1000);
        item1.put("quantity", 1);
        data.add(item1);

        Map<String, Object> item2 = new java.util.HashMap<>();
        item2.put("name", "Mouse");
        item2.put("price", 25);
        item2.put("quantity", 2);
        data.add(item2);

        Map<String, Object> item3 = new java.util.HashMap<>();
        item3.put("price", 50);
        item3.put("quantity", 3);
        data.add(item3);

        Map<String, Object> item4 = new java.util.HashMap<>();
        item4.put("name", "Keyboard");
        item4.put("price", 80);
        item4.put("quantity", 1);
        data.add(item4);

        Map<String, Object> options = new java.util.HashMap<>();
        options.put("discount", 0.1);

        List<ProcessedItem> result = processor.processData(data, options);
        System.out.println("Processed items: " + result);

        // Test strict processing (will throw exception for item3)
        try {
            processor.processStrict(data, options);
        } catch (IllegalArgumentException e) {
            System.err.println("Strict processing failed as expected: " + e.getMessage());
        }

        // Test with null options (should use 0.0 discount)
        List<ProcessedItem> resultNoOptions = processor.processData(data, null);
        System.out.println("Processed items without options: " + resultNoOptions);

        // Test with null data
        List<ProcessedItem> emptyResult = processor.processData(null, options);
        System.out.println("Processed null data: " + emptyResult);
    }
}
