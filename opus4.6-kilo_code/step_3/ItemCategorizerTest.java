// File: ItemCategorizerTest.java

import java.math.BigDecimal;

/**
 * Tests for {@link ItemCategorizer}.
 */
public final class ItemCategorizerTest {

    private ItemCategorizerTest() { }

    public static void main(String[] args) {
        testDefaultThresholdCheap();
        testDefaultThresholdExpensive();
        testDefaultThresholdBoundary();
        testCustomThreshold();
        testZeroThreshold();
        testNullThresholdThrows();
        testNegativeThresholdThrows();
        testNullTotalThrows();
        testGetThreshold();
        System.out.println("ItemCategorizerTest: ALL PASSED");
    }

    private static void testDefaultThresholdCheap() {
        ItemCategorizer cat = new ItemCategorizer();
        assertEqual(ItemCategory.CHEAP, cat.categorize(new BigDecimal("50")),
                "testDefaultThresholdCheap");
    }

    private static void testDefaultThresholdExpensive() {
        ItemCategorizer cat = new ItemCategorizer();
        assertEqual(ItemCategory.EXPENSIVE, cat.categorize(new BigDecimal("150")),
                "testDefaultThresholdExpensive");
    }

    private static void testDefaultThresholdBoundary() {
        ItemCategorizer cat = new ItemCategorizer();
        // exactly 100 should be CHEAP (strictly above = expensive)
        assertEqual(ItemCategory.CHEAP, cat.categorize(new BigDecimal("100.00")),
                "testDefaultThresholdBoundary: at threshold");
        assertEqual(ItemCategory.EXPENSIVE, cat.categorize(new BigDecimal("100.01")),
                "testDefaultThresholdBoundary: just above");
    }

    private static void testCustomThreshold() {
        ItemCategorizer cat = new ItemCategorizer(new BigDecimal("50"));
        assertEqual(ItemCategory.CHEAP, cat.categorize(new BigDecimal("50")),
                "testCustomThreshold: at threshold");
        assertEqual(ItemCategory.EXPENSIVE, cat.categorize(new BigDecimal("50.01")),
                "testCustomThreshold: above threshold");
        assertEqual(ItemCategory.CHEAP, cat.categorize(new BigDecimal("49.99")),
                "testCustomThreshold: below threshold");
    }

    private static void testZeroThreshold() {
        ItemCategorizer cat = new ItemCategorizer(BigDecimal.ZERO);
        assertEqual(ItemCategory.CHEAP, cat.categorize(BigDecimal.ZERO),
                "testZeroThreshold: zero total");
        assertEqual(ItemCategory.EXPENSIVE, cat.categorize(new BigDecimal("0.01")),
                "testZeroThreshold: tiny total");
    }

    private static void testNullThresholdThrows() {
        try {
            new ItemCategorizer(null);
            fail("testNullThresholdThrows: expected NullPointerException");
        } catch (NullPointerException e) { /* expected */ }
    }

    private static void testNegativeThresholdThrows() {
        try {
            new ItemCategorizer(new BigDecimal("-1"));
            fail("testNegativeThresholdThrows: expected IllegalArgumentException");
        } catch (IllegalArgumentException e) { /* expected */ }
    }

    private static void testNullTotalThrows() {
        try {
            new ItemCategorizer().categorize(null);
            fail("testNullTotalThrows: expected NullPointerException");
        } catch (NullPointerException e) { /* expected */ }
    }

    private static void testGetThreshold() {
        ItemCategorizer cat = new ItemCategorizer(new BigDecimal("200"));
        assertTrue(new BigDecimal("200").compareTo(cat.getThreshold()) == 0,
                "testGetThreshold");
    }

    // --- helpers ---

    private static void assertEqual(Object expected, Object actual, String label) {
        if (!expected.equals(actual)) {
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
