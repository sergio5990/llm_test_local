// File: PriceCalculatorTest.java

import java.math.BigDecimal;

/**
 * Tests for {@link PriceCalculator}.
 */
public final class PriceCalculatorTest {

    private PriceCalculatorTest() { }

    public static void main(String[] args) {
        testBasicCalculation();
        testZeroDiscount();
        testFullDiscount();
        testZeroQuantity();
        testZeroPrice();
        testRoundingHalfUp();
        testNullItemThrows();
        testNullDiscountThrows();
        testNegativeDiscountThrows();
        testDiscountAboveOneThrows();
        System.out.println("PriceCalculatorTest: ALL PASSED");
    }

    private static final PriceCalculator calc = new PriceCalculator();

    private static void testBasicCalculation() {
        // 1000 * 1 * (1 - 0.1) = 900.00
        Item item = new Item("Laptop", new BigDecimal("1000"), 1);
        BigDecimal result = calc.calculateTotal(item, new BigDecimal("0.1"));
        assertEqual(new BigDecimal("900.00"), result, "testBasicCalculation");
    }

    private static void testZeroDiscount() {
        // 25 * 2 * (1 - 0) = 50.00
        Item item = new Item("Mouse", new BigDecimal("25"), 2);
        BigDecimal result = calc.calculateTotal(item, BigDecimal.ZERO);
        assertEqual(new BigDecimal("50.00"), result, "testZeroDiscount");
    }

    private static void testFullDiscount() {
        // 100 * 3 * (1 - 1) = 0.00
        Item item = new Item("Free", new BigDecimal("100"), 3);
        BigDecimal result = calc.calculateTotal(item, BigDecimal.ONE);
        assertTrue(result.compareTo(BigDecimal.ZERO) == 0, "testFullDiscount: should be zero");
    }

    private static void testZeroQuantity() {
        Item item = new Item("Empty", new BigDecimal("50"), 0);
        BigDecimal result = calc.calculateTotal(item, new BigDecimal("0.1"));
        assertTrue(result.compareTo(BigDecimal.ZERO) == 0, "testZeroQuantity: should be zero");
    }

    private static void testZeroPrice() {
        Item item = new Item("Free", BigDecimal.ZERO, 10);
        BigDecimal result = calc.calculateTotal(item, new BigDecimal("0.1"));
        assertTrue(result.compareTo(BigDecimal.ZERO) == 0, "testZeroPrice: should be zero");
    }

    private static void testRoundingHalfUp() {
        // 33.33 * 3 * (1 - 0.1) = 33.33 * 3 * 0.9 = 89.991 -> 89.99 (HALF_UP)
        Item item = new Item("Tricky", new BigDecimal("33.33"), 3);
        BigDecimal result = calc.calculateTotal(item, new BigDecimal("0.1"));
        assertEqual(new BigDecimal("89.99"), result, "testRoundingHalfUp");
    }

    private static void testNullItemThrows() {
        try {
            calc.calculateTotal(null, new BigDecimal("0.1"));
            fail("testNullItemThrows: expected NullPointerException");
        } catch (NullPointerException e) { /* expected */ }
    }

    private static void testNullDiscountThrows() {
        try {
            Item item = new Item("X", BigDecimal.ONE, 1);
            calc.calculateTotal(item, null);
            fail("testNullDiscountThrows: expected NullPointerException");
        } catch (NullPointerException e) { /* expected */ }
    }

    private static void testNegativeDiscountThrows() {
        try {
            Item item = new Item("X", BigDecimal.ONE, 1);
            calc.calculateTotal(item, new BigDecimal("-0.1"));
            fail("testNegativeDiscountThrows: expected IllegalArgumentException");
        } catch (IllegalArgumentException e) { /* expected */ }
    }

    private static void testDiscountAboveOneThrows() {
        try {
            Item item = new Item("X", BigDecimal.ONE, 1);
            calc.calculateTotal(item, new BigDecimal("1.5"));
            fail("testDiscountAboveOneThrows: expected IllegalArgumentException");
        } catch (IllegalArgumentException e) { /* expected */ }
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
