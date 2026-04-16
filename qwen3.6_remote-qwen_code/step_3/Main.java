import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Main entry point demonstrating the use of {@link DataProcessor}.
 *
 * <p>This class sets up sample data and options, then processes them
 * through the {@code DataProcessor} and prints the results.</p>
 */
public class Main {

    /**
     * Runs the data processing example.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        DataProcessor processor = new DataProcessor();
        List<Map<String, Object>> data = new ArrayList<>();

        // Item 1: Laptop
        Map<String, Object> item1 = new HashMap<>();
        item1.put("name", "Laptop");
        item1.put("price", 1000);
        item1.put("quantity", 1);
        data.add(item1);

        // Item 2: Mouse
        Map<String, Object> item2 = new HashMap<>();
        item2.put("name", "Mouse");
        item2.put("price", 25);
        item2.put("quantity", 2);
        data.add(item2);

        // Item 3: Missing name (will default to "Unnamed")
        Map<String, Object> item3 = new HashMap<>();
        item3.put("price", 50);
        item3.put("quantity", 3);
        data.add(item3);

        // Item 4: Keyboard
        Map<String, Object> item4 = new HashMap<>();
        item4.put("name", "Keyboard");
        item4.put("price", 80);
        item4.put("quantity", 1);
        data.add(item4);

        // Options with 10% discount
        Map<String, Object> options = new HashMap<>();
        options.put("discount", 0.1);

        List<ProcessedItem> result = processor.processData(data, options);
        System.out.println(result);

        // Demonstrate configurable threshold
        PriceCalculator customCalculator = new PriceCalculator(new BigDecimal("50.00"));
        System.out.println("Category for 75.00 with $50 threshold: " + customCalculator.categorize(new BigDecimal("75.00")));
    }
}
