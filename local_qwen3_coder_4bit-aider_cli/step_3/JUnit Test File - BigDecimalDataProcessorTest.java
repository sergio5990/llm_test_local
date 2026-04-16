import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.*;

public class BigDecimalDataProcessorTest {
    
    @Test
    public void testCorrectCalculationWithRounding() {
        BigDecimalCalculationService calculationService = new BigDecimalCalculationService();
        
        Map<String, Object> item = new HashMap<>();
        item.put("price", 10.50);
        item.put("quantity", 3);
        
        Map<String, Object> options = new HashMap<>();
        options.put("discount", 0.1);
        
        BigDecimal result = calculationService.calculateTotal(item, options);
        assertEquals(new BigDecimal("28.35"), result);
    }
    
    @Test
    public void testCategoryAssignmentWithCustomThreshold() {
        BigDecimalDataCategorizer categorizer = new BigDecimalDataCategorizer();
        
        // Test with threshold of 100
        BigDecimal expensiveThreshold = new BigDecimal("100");
        
        // Item with total > 100 should be expensive
        Category category1 = categorizer.categorize(new BigDecimal("150"), expensiveThreshold);
        assertEquals(Category.EXPENSIVE, category1);
        
        // Item with total <= 100 should be cheap
        Category category2 = categorizer.categorize(new BigDecimal("50"), expensiveThreshold);
        assertEquals(Category.CHEAP, category2);
    }
    
    @Test
    public void testSkippingInvalidItems() {
        BigDecimalCalculationService calculationService = new BigDecimalCalculationService();
        DataValidator dataValidator = new DataValidator();
        BigDecimalDataCategorizer categorizer = new BigDecimalDataCategorizer();
        
        BigDecimalDataProcessor processor = new BigDecimalDataProcessor(
            calculationService, dataValidator, categorizer);
        
        List<Map<String, Object>> data = new ArrayList<>();
        
        // Valid item
        Map<String, Object> validItem = new HashMap<>();
        validItem.put("name", "Laptop");
        validItem.put("price", 1000);
        validItem.put("quantity", 1);
        data.add(validItem);
        
        // Invalid item (missing price)
        Map<String, Object> invalidItem = new HashMap<>();
        invalidItem.put("name", "Mouse");
        invalidItem.put("quantity", 2);
        data.add(invalidItem);
        
        Map<String, Object> options = new HashMap<>();
        List<ProcessedItem> result = processor.processData(data, options);
        
        // Should only process the valid item
        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).name());
    }
    
    @Test
    public void testBatchContinuesAfterErrors() {
        BigDecimalCalculationService calculationService = new BigDecimalCalculationService();
        DataValidator dataValidator = new DataValidator();
        BigDecimalDataCategorizer categorizer = new BigDecimalDataCategorizer();
        
        BigDecimalDataProcessor processor = new BigDecimalDataProcessor(
            calculationService, dataValidator, categorizer);
        
        List<Map<String, Object>> data = new ArrayList<>();
        
        // Valid item
        Map<String, Object> validItem1 = new HashMap<>();
        validItem1.put("name", "Laptop");
        validItem1.put("price", 1000);
        validItem1.put("quantity", 1);
        data.add(validItem1);
        
        // Invalid item (negative price)
        Map<String, Object> invalidItem = new HashMap<>();
        invalidItem.put("name", "Mouse");
        invalidItem.put("price", -25);
        invalidItem.put("quantity", 2);
        data.add(invalidItem);
        
        // Another valid item
        Map<String, Object> validItem2 = new HashMap<>();
        validItem2.put("name", "Keyboard");
        validItem2.put("price", 80);
        validItem2.put("quantity", 1);
        data.add(validItem2);
        
        Map<String, Object> options = new HashMap<>();
        List<ProcessedItem> result = processor.processData(data, options);
        
        // Should process both valid items and skip the invalid one
        assertEquals(2, result.size());
    }
}
