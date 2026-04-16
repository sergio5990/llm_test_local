import java.util.List;
import java.util.Map;

/**
 * Service that provides a clean interface for data processing operations.
 */
public class BigDecimalDataProcessorService {
    
    private final BigDecimalDataProcessor dataProcessor;
    
    /**
     * Constructs a new DataProcessorService with the specified data processor.
     *
     * @param dataProcessor The data processor to use for processing
     */
    public BigDecimalDataProcessorService(BigDecimalDataProcessor dataProcessor) {
        this.dataProcessor = dataProcessor;
    }
    
    /**
     * Processes a list of data items by calculating totals and categorizing them.
     *
     * @param data List of maps containing item data with possible "name", "price", and "quantity" keys
     * @param options Map containing processing options such as "discount"
     * @return List of processed items with calculated totals and categories
     * @throws IllegalArgumentException if data is null or contains invalid items
     */
    public List<ProcessedItem> processData(List<Map<String, Object>> data, Map<String, Object> options) {
        return dataProcessor.processData(data, options);
    }
}
