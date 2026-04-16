import com.example.dataprocessor.*;
import java.math.BigDecimal;
import java.util.*;

/**
 * Main entry point for the refactored DataProcessor application.
 */
public class DataProcessor {
    public static void main(String[] args) {
        PricingCalculator calculator = new PricingCalculator();
        DataProcessorService service = new DataProcessorService(calculator);

        List<Map<String, Object>> data = new ArrayList<>();

        // Item 1: Laptop
        Map<String, Object> item1 = new HashMap<>();
        item1.put("name", "Laptop");
        item1.put("price", 1000.0); // Changed from string to double for standard test
        item1.put("quantity", 1);
        data.add(item1);

        // Item 2: Mouse
        Map<String, Object> item2 = new HashMap<>();
        item2.put("name", "Mouse");
        item2.put("price", 25.0);
        item2.put("quantity", 2);
        data.add(item2);

        // Item 3: Missing name (should default to Unnamed)
        Map<String, Object> item3 = new HashMap<>();
        item3.put("price", 50.0);
        item3.put("quantity", 3);
        data.add(item3);

        // Item 4: Keyboard
        Map<String, Object> item4 = new HashMap<>();
        item4.put("name", "Keyboard");
        item4.put("price", 80.0);
        item4.put("quantity", 1);
        data.add(item4);

        // Item 5: Malformed item (missing price) - should be skipped but not crash the loop
        Map<String, Object> item5 = new HashMap<>();
        item5.put("name", "Broken Item");
        item5.put("quantity", 5);
        data.add(item5);

        // Item 6: Null element in list - should be skipped
        data.add(null);

        // Options with discount and custom threshold
        Map<String, Object> options = new HashMap<>();
        options.put("discount", 0.1);
        options.put("expensiveThreshold", 500.0);

        System.out.println("--- Running Standard Processing (with Custom Threshold) ---");
        try {
            List<ProcessedItem> result = service.processData(data, options);
            System.out.println("Processed Results:");
            for (ProcessedItem pi : result) {
                System.out.printf("- %s: Total=%s, Category=%s%n",
                    pi.name(), pi.total().toPlainString(), pi.category());
            }
        } catch (DataProcessingException e) {
            System.err.println("Failed to process data: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\n--- Testing Invalid Discount ---");
        Map<String, Object> badOptions = new HashMap<>();
        badOptions.put("discount", 1.5); // > 1.0
        try {
            service.processData(data, badOptions);
        } catch (Exception e) {
            System.out.println("Caught expected exception for invalid discount: " + e.getMessage());
        }

        System.out.println("\n--- Testing Null Input List ---");
        try {
            service.processData(null, options);
        } catch (DataProcessingException e) {
            System.out.println("Caught expected exception for null input: " + e.getMessage());
        }
    }
}
