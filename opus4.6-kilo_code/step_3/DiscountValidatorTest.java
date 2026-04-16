// File: DiscountValidatorTest.java

import java.math.BigDecimal;

/**
 * Tests for {@link DiscountValidator}.
 */
public final class DiscountValidatorTest {

    private DiscountValidatorTest() { }

    public static void main(String[] args) {
        testValidDiscountZero();
        testValidDiscountOne();
        testValidDiscountMiddle();
        testNullDiscountThrows();
        testNegativeDiscountThrows();
        testDiscountAboveOneThrows();
        testDiscountSlightlyAboveOneThrows();
        testDiscountSlightlyBelowZeroThrows();
        System.out.println("DiscountValidatorTest: ALL PASSED");
    }

    private static void testValidDiscountZero() {
        DiscountValidator.validate(BigDecimal.ZERO); // should not throw
    }

    private static void testValidDiscountOne() {
        DiscountValidator.validate(BigDecimal.ONE); // should not throw
    }

    private static void testValidDiscountMiddle() {
        DiscountValidator.validate(new BigDecimal("0.5")); // should not throw
    }

    private static void testNullDiscountThrows() {
        try {
            DiscountValidator.validate(null);
            fail("testNullDiscountThrows: expected NullPointerException");
        } catch (NullPointerException e) { /* expected */ }
    }

    private static void testNegativeDiscountThrows() {
        try {
            DiscountValidator.validate(new BigDecimal("-0.01"));
            fail("testNegativeDiscountThrows: expected IllegalArgumentException");
        } catch (IllegalArgumentException e) { /* expected */ }
    }

    private static void testDiscountAboveOneThrows() {
        try {
            DiscountValidator.validate(new BigDecimal("1.01"));
            fail("testDiscountAboveOneThrows: expected IllegalArgumentException");
        } catch (IllegalArgumentException e) { /* expected */ }
    }

    private static void testDiscountSlightlyAboveOneThrows() {
        try {
            DiscountValidator.validate(new BigDecimal("1.0000001"));
            fail("testDiscountSlightlyAboveOneThrows: expected IllegalArgumentException");
        } catch (IllegalArgumentException e) { /* expected */ }
    }

    private static void testDiscountSlightlyBelowZeroThrows() {
        try {
            DiscountValidator.validate(new BigDecimal("-0.0000001"));
            fail("testDiscountSlightlyBelowZeroThrows: expected IllegalArgumentException");
        } catch (IllegalArgumentException e) { /* expected */ }
    }

    // --- helpers ---

    private static void fail(String message) {
        throw new AssertionError(message);
    }
}
