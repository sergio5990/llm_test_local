import java.math.BigDecimal;
import java.util.*;

public class DataProcessorTest {

    public static void main(String[] args) {
        testProcessData_Success();
        testProcessData_InvalidItem_Skips();
        System.out.println("All tests passed!");
    }

    static void testProcessData_Success() {
        DataParser parser = new DataParser();
        PricingCalculator calculator = new PricingCalculator();
        CategoryService categoryService = new CategoryService(new BigDecimal("100.00"));
        DataProcessor processor = new DataProcessor(parser, calculator, categoryService);

        List<Map<String, Object>> data = new ArrayList<>();
        Map<String, Object> item1 = new HashMap<>();
        item1.put("name", "Laptop");
        item1.put("price", 1000);
        item1.put("quantity", 1);
        data.add(item1);

        Map<String, Object> options = new HashMap<>();
        options.put("discount", "0.1");

        List<ProcessedResult> results = processor.processData(data, options);

        if (results.size() != 1) throw new RuntimeException("Expected 1 result, got " + results.size());
        if (!"Laptop".equals(results.get(0).getName())) throw new RuntimeException("Name mismatch");
        if (new BigDecimal("900.00").compareTo(results.get(0).getTotal()) != 0) throw new RuntimeException("Total mismatch: " + results.get(0).getTotal());
        if (!"EXPENSIVE".equals(results.get(0).getCategory())) throw new RuntimeException("Category mismatch: " + results.get(0).getCategory());
        
        System.out.println("testProcessData_Success passed");
    }

    static void testProcessData_InvalidItem_Skips() {
        DataParser parser = new DataParser();
        PricingCalculator calculator = new PricingCalculator();
        CategoryService categoryService = new CategoryService();
        DataProcessor processor = new DataProcessor(parser, calculator, categoryService);

        List<Map<String, Object>> data = new ArrayList<>();
        Map<String, Object> invalidItem = new HashMap<>();
        invalidItem.put("name", "Broken");
        // missing price and quantity
        data.add(invalidItem);

        List<ProcessedResult> results = processor.processData(data, null);

        if (!results.isEmpty()) throw new RuntimeException("Expected 0 results, got " + results.size());
        
        System.out.println("testProcessData_InvalidItem_Skips passed");
    }
}
