// File: ItemCategoryTest.java

/**
 * Tests for {@link ItemCategory}.
 */
public final class ItemCategoryTest {

    private ItemCategoryTest() { }

    public static void main(String[] args) {
        testCheapLabel();
        testExpensiveLabel();
        testToStringCheap();
        testToStringExpensive();
        testEnumValues();
        testValueOf();
        System.out.println("ItemCategoryTest: ALL PASSED");
    }

    private static void testCheapLabel() {
        assertEqual("cheap", ItemCategory.CHEAP.getLabel(), "testCheapLabel");
    }

    private static void testExpensiveLabel() {
        assertEqual("expensive", ItemCategory.EXPENSIVE.getLabel(), "testExpensiveLabel");
    }

    private static void testToStringCheap() {
        assertEqual("cheap", ItemCategory.CHEAP.toString(), "testToStringCheap");
    }

    private static void testToStringExpensive() {
        assertEqual("expensive", ItemCategory.EXPENSIVE.toString(), "testToStringExpensive");
    }

    private static void testEnumValues() {
        ItemCategory[] values = ItemCategory.values();
        assertEqual(2, values.length, "testEnumValues: length");
        assertEqual(ItemCategory.CHEAP, values[0], "testEnumValues: first");
        assertEqual(ItemCategory.EXPENSIVE, values[1], "testEnumValues: second");
    }

    private static void testValueOf() {
        assertEqual(ItemCategory.CHEAP, ItemCategory.valueOf("CHEAP"), "testValueOf: CHEAP");
        assertEqual(ItemCategory.EXPENSIVE, ItemCategory.valueOf("EXPENSIVE"), "testValueOf: EXPENSIVE");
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
}
