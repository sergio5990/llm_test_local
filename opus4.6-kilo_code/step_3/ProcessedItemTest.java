// File: ProcessedItemTest.java

import java.math.BigDecimal;

/**
 * Tests for {@link ProcessedItem}.
 */
public final class ProcessedItemTest {

    private ProcessedItemTest() { }

    public static void main(String[] args) {
        testValidConstruction();
        testNullNameThrows();
        testNullTotalThrows();
        testNullCategoryThrows();
        testNegativeTotalThrows();
        testGetters();
        testToString();
        testEqualsAndHashCode();
        testEqualsDifferentScale();
        testNotEqualsDifferentName();
        testNotEqualsDifferentTotal();
        testNotEqualsDifferentCategory();
        testEqualsNull();
        testEqualsWrongType();
        System.out.println("ProcessedItemTest: ALL PASSED");
    }

    private static void testValidConstruction() {
        ProcessedItem pi = new ProcessedItem("X", new BigDecimal("100.00"), ItemCategory.EXPENSIVE);
        assertEqual("X", pi.getName(), "testValidConstruction: name");
        assertEqual(new BigDecimal("100.00"), pi.getTotal(), "testValidConstruction: total");
        assertEqual(ItemCategory.EXPENSIVE, pi.getCategory(), "testValidConstruction: category");
    }

    private static void testNullNameThrows() {
        try {
            new ProcessedItem(null, BigDecimal.ONE, ItemCategory.CHEAP);
            fail("testNullNameThrows: expected NullPointerException");
        } catch (NullPointerException e) { /* expected */ }
    }

    private static void testNullTotalThrows() {
        try {
            new ProcessedItem("X", null, ItemCategory.CHEAP);
            fail("testNullTotalThrows: expected NullPointerException");
        } catch (NullPointerException e) { /* expected */ }
    }

    private static void testNullCategoryThrows() {
        try {
            new ProcessedItem("X", BigDecimal.ONE, null);
            fail("testNullCategoryThrows: expected NullPointerException");
        } catch (NullPointerException e) { /* expected */ }
    }

    private static void testNegativeTotalThrows() {
        try {
            new ProcessedItem("X", new BigDecimal("-1"), ItemCategory.CHEAP);
            fail("testNegativeTotalThrows: expected IllegalArgumentException");
        } catch (IllegalArgumentException e) { /* expected */ }
    }

    private static void testGetters() {
        ProcessedItem pi = new ProcessedItem("Y", new BigDecimal("50.00"), ItemCategory.CHEAP);
        assertEqual("Y", pi.getName(), "testGetters: name");
        assertEqual(new BigDecimal("50.00"), pi.getTotal(), "testGetters: total");
        assertEqual(ItemCategory.CHEAP, pi.getCategory(), "testGetters: category");
    }

    private static void testToString() {
        ProcessedItem pi = new ProcessedItem("Z", new BigDecimal("200"), ItemCategory.EXPENSIVE);
        String s = pi.toString();
        assertTrue(s.contains("Z"), "testToString: contains name");
        assertTrue(s.contains("200"), "testToString: contains total");
        assertTrue(s.contains("expensive"), "testToString: contains category");
    }

    private static void testEqualsAndHashCode() {
        ProcessedItem a = new ProcessedItem("A", new BigDecimal("10"), ItemCategory.CHEAP);
        ProcessedItem b = new ProcessedItem("A", new BigDecimal("10"), ItemCategory.CHEAP);
        assertTrue(a.equals(b), "testEqualsAndHashCode: equals");
        assertEqual(a.hashCode(), b.hashCode(), "testEqualsAndHashCode: hashCode");
    }

    private static void testEqualsDifferentScale() {
        ProcessedItem a = new ProcessedItem("A", new BigDecimal("10.0"), ItemCategory.CHEAP);
        ProcessedItem b = new ProcessedItem("A", new BigDecimal("10.00"), ItemCategory.CHEAP);
        assertTrue(a.equals(b), "testEqualsDifferentScale: equals");
        assertEqual(a.hashCode(), b.hashCode(), "testEqualsDifferentScale: hashCode");
    }

    private static void testNotEqualsDifferentName() {
        ProcessedItem a = new ProcessedItem("A", new BigDecimal("10"), ItemCategory.CHEAP);
        ProcessedItem b = new ProcessedItem("B", new BigDecimal("10"), ItemCategory.CHEAP);
        assertTrue(!a.equals(b), "testNotEqualsDifferentName");
    }

    private static void testNotEqualsDifferentTotal() {
        ProcessedItem a = new ProcessedItem("A", new BigDecimal("10"), ItemCategory.CHEAP);
        ProcessedItem b = new ProcessedItem("A", new BigDecimal("20"), ItemCategory.CHEAP);
        assertTrue(!a.equals(b), "testNotEqualsDifferentTotal");
    }

    private static void testNotEqualsDifferentCategory() {
        ProcessedItem a = new ProcessedItem("A", new BigDecimal("10"), ItemCategory.CHEAP);
        ProcessedItem b = new ProcessedItem("A", new BigDecimal("10"), ItemCategory.EXPENSIVE);
        assertTrue(!a.equals(b), "testNotEqualsDifferentCategory");
    }

    private static void testEqualsNull() {
        ProcessedItem a = new ProcessedItem("A", new BigDecimal("10"), ItemCategory.CHEAP);
        assertTrue(!a.equals(null), "testEqualsNull");
    }

    private static void testEqualsWrongType() {
        ProcessedItem a = new ProcessedItem("A", new BigDecimal("10"), ItemCategory.CHEAP);
        assertTrue(!a.equals("not a ProcessedItem"), "testEqualsWrongType");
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
