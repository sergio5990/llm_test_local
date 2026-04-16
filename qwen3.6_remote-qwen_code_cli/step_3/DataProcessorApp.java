import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Entry point for the DataProcessor application.
 *
 * <p>Constructs sample data and options, invokes {@link DataProcessorService},
 * and prints the results to standard output.</p>
 */
public final class DataProcessorApp {

    private DataProcessorApp() {
        // prevent instantiation
    }

    /**
     * Runs the sample processing pipeline.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        DataProcessorService processor = new DataProcessorService();
        List<Map<String, Object>> data = buildSampleData();
        Map<String, Object> options = buildOptions();

        try {
            List<ProcessedItem> result = processor.processData(data, options);
            System.out.println(result);
        } catch (InvalidDiscountException e) {
            System.err.println("Invalid discount configuration: " + e.getMessage());
        }
    }

    /**
     * Builds the same sample data set used in the original DataProcessor.main.
     *
     * @return a list of four item maps
     */
    private static List<Map<String, Object>> buildSampleData() {
        List<Map<String, Object>> data = new ArrayList<>();

        Map<String, Object> item1 = new HashMap<>();
        item1.put("name", "Laptop");
        item1.put("price", BigDecimal.valueOf(1000));
        item1.put("quantity", 1);
        data.add(item1);

        Map<String, Object> item2 = new HashMap<>();
        item2.put("name", "Mouse");
        item2.put("price", BigDecimal.valueOf(25));
        item2.put("quantity", 2);
        data.add(item2);

        // Intentionally missing "name" key – should default to "Unnamed"
        Map<String, Object> item3 = new HashMap<>();
        item3.put("price", BigDecimal.valueOf(50));
        item3.put("quantity", 3);
        data.add(item3);

        Map<String, Object> item4 = new HashMap<>();
        item4.put("name", "Keyboard");
        item4.put("price", BigDecimal.valueOf(80));
        item4.put("quantity", 1);
        data.add(item4);

        return data;
    }

    /**
     * Builds the options map with a 10 % discount.
     *
     * @return the options map
     */
    private static Map<String, Object> buildOptions() {
        Map<String, Object> options = new HashMap<>();
        options.put("discount", BigDecimal.valueOf(0.1));
        return options;
    }
}
