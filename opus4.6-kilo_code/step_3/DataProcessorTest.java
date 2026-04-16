// File: DataProcessorTest.java

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Tests for {@link DataProcessor}.
 */
public final class DataProcessorTest {

    private DataProcessorTest() { }

    public static void main(String[] args) {
        testDefaultConstructor();
        testThresholdConstructor();
        testFullConstructor();
        testBasicProcessing();
        testEmptyList();
        testNullItemSkipped();
        testZeroDiscount();
        testFullDiscount();
        testNullItemsListThrows();
        testNullDiscountThrows();
        testInvalidDiscountThrows();
        testNullCalculatorThrows();
        testNullCategorizerThrows();
        testCategorization();
        System.out.println("DataProcessorTest: ALL PASSED");
    }

    private static void testDefaultConstructor() {
        DataProcessor dp = new DataProcessor();
        // should not throw
        List<ProcessedItem> result = dp.processData(Collections.emptyList(), BigDecimal.ZERO);
        assertEqual(0, result.size(), "testDefaultConstructor: empty result");
    }

    private static void testThresholdConstructor() {
        DataProcessor dp = new DataProcessor(new BigDecimal("50"));
        List<Item> items = Collections.singletonList(new Item("A", new BigDecimal("60"), 1));
        List<ProcessedItem> result = dp.processData(items, BigDecimal.ZERO);
        assertEqual(1, result.size(), "testThresholdConstructor: size");
        assertEqual(ItemCategory.EXPENSIVE, result.get(0).getCategory(),
                "testThresholdConstructor: category");
    }

    private static void testFullConstructor() {
        DataProcessor dp = new DataProcessor(new PriceCalculator(), new ItemCategorizer());
        List<ProcessedItem> result = dp.processData(Collections.emptyList(), BigDecimal.ZERO);
        assertEqual(0, result.size(), "testFullConstructor: empty result");
    }

    private static void testBasicProcessing() {
        DataProcessor dp = new DataProcessor();
        List<Item> items = new ArrayList<>();
        items.add(new Item("Laptop", new BigDecimal("1000"), 1));
        items.add(new Item("Mouse", new BigDecimal("25"), 2));

        List<ProcessedItem> result = dp.processData(items, new BigDecimal("0.1"));

        assertEqual(2, result.size(), "testBasicProcessing: size");

        // Laptop: 1000 * 1 * 0.9 = 900.00
        assertEqual("Laptop", result.get(0).getName(), "testBasicProcessing: name[0]");
        assertTrue(new BigDecimal("900.00").compareTo(result.get(0).getTotal()) == 0,
                "testBasicProcessing: total[0]");
        assertEqual(ItemCategory.EXPENSIVE, result.get(0).getCategory(),
                "testBasicProcessing: category[0]");

        // Mouse: 25 * 2 * 0.9 = 45.00
        assertEqual("Mouse", result.get(1).getName(), "testBasicProcessing: name[1]");
        assertTrue(new BigDecimal("45.00").compareTo(result.get(1).getTotal()) == 0,
                "testBasicProcessing: total[1]");
        assertEqual(ItemCategory.CHEAP, result.get(1).getCategory(),
                "testBasicProcessing: category[1]");
    }

    private static void testEmptyList() {
        DataProcessor dp = new DataProcessor();
        List<ProcessedItem> result = dp.processData(new ArrayList<>(), new BigDecimal("0.1"));
        assertEqual(0, result.size(), "testEmptyList: size");
    }

    private static void testNullItemSkipped() {
        DataProcessor dp = new DataProcessor();
        List<Item> items = new ArrayList<>();
        items.add(new Item("A", new BigDecimal("10"), 1));
        items.add(null);
        items.add(new Item("B", new BigDecimal("20"), 1));

        List<ProcessedItem> result = dp.processData(items, BigDecimal.ZERO);
        assertEqual(2, result.size(), "testNullItemSkipped: size");
        assertEqual("A", result.get(0).getName(), "testNullItemSkipped: first");
        assertEqual("B", result.get(1).getName(), "testNullItemSkipped: second");
    }

    private static void testZeroDiscount() {
        DataProcessor dp = new DataProcessor();
        List<Item> items = Collections.singletonList(new Item("X", new BigDecimal("100"), 2));
        List<ProcessedItem> result = dp.processData(items, BigDecimal.ZERO);
        assertTrue(new BigDecimal("200.00").compareTo(result.get(0).getTotal()) == 0,
                "testZeroDiscount: total");
    }

    private static void testFullDiscount() {
        DataProcessor dp = new DataProcessor();
        List<Item> items = Collections.singletonList(new Item("X", new BigDecimal("100"), 2));
        List<ProcessedItem> result = dp.processData(items, BigDecimal.ONE);
        assertTrue(BigDecimal.ZERO.compareTo(result.get(0).getTotal()) == 0,
                "testFullDiscount: total should be zero");
    }

    private static void testNullItemsListThrows() {
        try {
            new DataProcessor().processData(null, BigDecimal.ZERO);
            fail("testNullItemsListThrows: expected NullPointerException");
        } catch (NullPointerException e) { /* expected */ }
    }

    private static void testNullDiscountThrows() {
        try {
            new DataProcessor().processData(new ArrayList<>(), null);
            fail("testNullDiscountThrows: expected NullPointerException");
        } catch (NullPointerException e) { /* expected */ }
    }

    private static void testInvalidDiscountThrows() {
        try {
            new DataProcessor().processData(new ArrayList<>(), new BigDecimal("1.5"));
            fail("testInvalidDiscountThrows: expected IllegalArgumentException");
        } catch (IllegalArgumentException e) { /* expected */ }
    }

    private static void testNullCalculatorThrows() {
        try {
            new DataProcessor(null, new ItemCategorizer());
            fail("testNullCalculatorThrows: expected NullPointerException");
        } catch (NullPointerException e) { /* expected */ }
    }

    private static void testNullCategorizerThrows() {
        try {
            new DataProcessor(new PriceCalculator(), null);
            fail("testNullCategorizerThrows: expected NullPointerException");
        } catch (NullPointerException e) { /* expected */ }
    }

    private static void testCategorization() {
        // Custom threshold of 50
        DataProcessor dp = new DataProcessor(new BigDecimal("50"));
        List<Item> items = new ArrayList<>();
        items.add(new Item("Cheap", new BigDecimal("10"), 1));   // 10 * 0.9 = 9.00 -> cheap
        items.add(new Item("Expensive", new BigDecimal("100"), 1)); // 100 * 0.9 = 90.00 -> expensive

        List<ProcessedItem> result = dp.processData(items, new BigDecimal("0.1"));
        assertEqual(ItemCategory.CHEAP, result.get(0).getCategory(),
                "testCategorization: cheap item");
        assertEqual(ItemCategory.EXPENSIVE, result.get(1).getCategory(),
                "testCategorization: expensive item");
    }

    // --- helpers ---

    private static void assertEqual(Object expected, Object actual, String label) {
        if (!expected.equals(actual)) {
            throw new AssertionError(label + ": expected <" + expected + "> but got <" + actual + ">");
        }
    }

    private static void assertEqual(int expected, int actual, String label) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected <" + expected + "> but got <" + actual + ">");
        }
    }

    private static void assertTrue(boolean condition, String label) {
        if (!condition) {
            throw new AssertionError(label + ": expected true");
        }
    }

    private static void fail(String message) {
        throw new AssertionError(message);
    }
}
