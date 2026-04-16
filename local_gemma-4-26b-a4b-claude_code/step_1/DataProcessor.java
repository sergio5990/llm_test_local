import com.example.dataprocessor.*;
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
        item1.put("price", 1000.0);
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

        // Options with discount
        Map<String, Object> options = new HashMap<>();
        options.put("discount", 0.1);

        try {
            List<ProcessedItem> result = service.processData(data, options);
            System.out.println("Processed Results:");
            for (ProcessedItem pi : result) {
                System.out.printf("- %s: Total=%.2f, Category=%s%n",
                    pi.name(), pi.total(), pi.category());
            }
        } catch (DataProcessingException e) {
            System.err.println("Failed to process data: " + e.getMessage());
            e.printStackTrace();
        }

        // Test Error Handling: Item with missing price
        System.out.println("\nTesting error handling with invalid item:");
        List<Map<String, Object>> badData = new ArrayList<>();
        Map<String, Object> badItem = new HashMap<>();
        badItem.put("name", "Broken Item");
        badItem.put("quantity", 5); // Missing price
        badData.add(badItem);

        try {
            service.processData(badData, options);
        } catch (DataProcessingException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
    }
}
