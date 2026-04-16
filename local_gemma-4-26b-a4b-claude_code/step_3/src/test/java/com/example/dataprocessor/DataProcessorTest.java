package com.example.dataprocessor;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class DataProcessorTest {

    private PricingCalculator calculator;
    private DataProcessorService service;

    @BeforeEach
    void setUp() {
        calculator = new PricingCalculator();
        service = new DataProcessorService(calculator);
    }

    @Test
    void testCalculateTotalWithRounding() {
        // 10.50 * 3 * (1 - 0.1) = 31.5 * 0.9 = 28.35
        Map<String, Object> itemMap = new HashMap<>();
        itemMap.put("name", "Test Item");
        itemMap.put("price", 10.50);
        itemMap.put("quantity", 3);

        Map<String, Object> options = new HashMap<>();
        options.put("discount", 0.1);

        List<Map<String, Object>> data = Collections.singletonList(itemMap);
        List<ProcessedItem> results = service.processData(data, options);

        assertEquals(1, results.size());
        assertEquals(new BigDecimal("28.35"), results.get(0).total());
    }

    @Test
    void testCategoryAssignmentWithCustomThreshold() {
        Map<String, Object> itemMap = new HashMap<>();
        itemMap.put("name", "Expensive Item");
        itemMap.put("price", 200.0);
        itemMap.put("quantity", 1);

        Map<String, Object> options = new HashMap<>();
        options.put("expensiveThreshold", 150.0);

        List<Map<String, Object>> data = Collections.singletonList(itemMap);
        List<ProcessedItem> results = service.processData(data, options);

        assertEquals(Category.EXPENSIVE, results.get(0).category());

        options.put("expensiveThreshold", 250.0);
        results = service.processData(data, options);
        assertEquals(Category.CHEAP, results.get(0).category());
    }

    @Test
    void testContinueOnError() {
        List<Map<String, Object>> data = new ArrayList<>();

        // Valid item
        Map<String, Object> item1 = new HashMap<>();
        item1.put("name", "Valid");
        item1.put("price", 10.0);
        item1.put("quantity", 1);
        data.add(item1);

        // Malformed item (missing price)
        Map<String, Object> item2 = new HashMap<>();
        item2.put("name", "Broken");
        item2.put("quantity", 5);
        data.add(item2);

        // Null item
        data.add(null);

        // Another valid item
        Map<String, Object> item3 = new HashMap<>();
        item3.put("name", "Valid 2");
        item3.put("price", 20.0);
        item3.put("quantity", 1);
        data.add(item3);

        List<ProcessedItem> results = service.processData(data, null);

        assertEquals(2, results.size());
        assertEquals("Valid", results.get(0).name());
        assertEquals("Valid 2", results.get(1).name());
    }

    @Test
    void testInvalidDiscountThrowsException() {
        Map<String, Object> itemMap = new HashMap<>();
        itemMap.put("price", 10.0);
        itemMap.put("quantity", 1);
        List<Map<String, Object>> data = Collections.singletonList(itemMap);

        Map<String, Object> badOptions = new HashMap<>();
        badOptions.put("discount", 1.5);

        assertThrows(Exception.class, () -> service.processData(data, badOptions));
    }
}
