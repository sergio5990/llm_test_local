// File: ItemTest.java

import java.math.BigDecimal;

/**
 * Tests for {@link Item}.
 */
public final class ItemTest {

    private ItemTest() { }

    public static void main(String[] args) {
        testValidConstruction();
        testNullNameThrows();
        testNullPriceThrows();
        testNegativePriceThrows();
        testNegativeQuantityThrows();
        testGetters();
        testToString();
        testEqualsAndHashCode();
        testEqualsDifferentScale();
        testNotEqualsDifferentName();
        testNotEqualsDifferentPrice();
        testNotEqualsDifferentQuantity();
        testEqualsNull();
        testEqualsWrongType();
        System.out.println("ItemTest: ALL PASSED");
    }

    private static void testValidConstruction() {
        Item item = new Item("Widget", new BigDecimal("9.99"), 5);
        assertEqual("Widget", item.getName(), "testValidConstruction: name");
        assertEqual(new BigDecimal("9.99"), item.getPrice(), "testValidConstruction: price");
        assertEqual(5, item.getQuantity(), "testValidConstruction: quantity");
    }

    private static void testNullNameThrows() {
        try {
            new Item(null, BigDecimal.ONE, 1);
            fail("testNullNameThrows: expected NullPointerException");
        } catch (NullPointerException e) {
            // expected
        }
    }

    private static void testNullPriceThrows() {
        try {
            new Item("X", null, 1);
            fail("testNullPriceThrows: expected NullPointerException");
        } catch (NullPointerException e) {
            // expected
        }
    }

    private static void testNegativePriceThrows() {
        try {
            new Item("X", new BigDecimal("-1"), 1);
            fail("testNegativePriceThrows: expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // expected
        }
    }

    private static void testNegativeQuantityThrows() {
        try {
            new Item("X", BigDecimal.ONE, -1);
            fail("testNegativeQuantityThrows: expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // expected
        }
    }

    private static void testGetters() {
        Item item = new Item("Gadget", new BigDecimal("42.50"), 3);
        assertEqual("Gadget", item.getName(), "testGetters: name");
        assertEqual(new BigDecimal("42.50"), item.getPrice(), "testGetters: price");
        assertEqual(3, item.getQuantity(), "testGetters: quantity");
    }

    private static void testToString() {
        Item item = new Item("Pen", new BigDecimal("1.50"), 10);
        String s = item.toString();
        assertTrue(s.contains("Pen"), "testToString: contains name");
        assertTrue(s.contains("1.50"), "testToString: contains price");
        assertTrue(s.contains("10"), "testToString: contains quantity");
    }

    private static void testEqualsAndHashCode() {
        Item a = new Item("A", new BigDecimal("10"), 2);
        Item b = new Item("A", new BigDecimal("10"), 2);
        assertTrue(a.equals(b), "testEqualsAndHashCode: equals");
        assertEqual(a.hashCode(), b.hashCode(), "testEqualsAndHashCode: hashCode");
    }

    private static void testEqualsDifferentScale() {
        Item a = new Item("A", new BigDecimal("10.0"), 2);
        Item b = new Item("A", new BigDecimal("10.00"), 2);
        assertTrue(a.equals(b), "testEqualsDifferentScale: equals");
        assertEqual(a.hashCode(), b.hashCode(), "testEqualsDifferentScale: hashCode");
    }

    private static void testNotEqualsDifferentName() {
        Item a = new Item("A", new BigDecimal("10"), 2);
        Item b = new Item("B", new BigDecimal("10"), 2);
        assertTrue(!a.equals(b), "testNotEqualsDifferentName");
    }

    private static void testNotEqualsDifferentPrice() {
        Item a = new Item("A", new BigDecimal("10"), 2);
        Item b = new Item("A", new BigDecimal("20"), 2);
        assertTrue(!a.equals(b), "testNotEqualsDifferentPrice");
    }

    private static void testNotEqualsDifferentQuantity() {
        Item a = new Item("A", new BigDecimal("10"), 2);
        Item b = new Item("A", new BigDecimal("10"), 3);
        assertTrue(!a.equals(b), "testNotEqualsDifferentQuantity");
    }

    private static void testEqualsNull() {
        Item a = new Item("A", new BigDecimal("10"), 2);
        assertTrue(!a.equals(null), "testEqualsNull");
    }

    private static void testEqualsWrongType() {
        Item a = new Item("A", new BigDecimal("10"), 2);
        assertTrue(!a.equals("not an item"), "testEqualsWrongType");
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
