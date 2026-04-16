// File: AllTests.java

/**
 * Runs all test classes sequentially.
 * Each test class has its own {@code main} method that throws {@link AssertionError} on failure.
 */
public final class AllTests {

    private AllTests() { }

    public static void main(String[] args) {
        System.out.println("=== Running all tests ===\n");

        ItemTest.main(args);
        ProcessedItemTest.main(args);
        ItemCategoryTest.main(args);
        DiscountValidatorTest.main(args);
        PriceCalculatorTest.main(args);
        ItemCategorizerTest.main(args);
        DataProcessorTest.main(args);
        DataProcessorAppTest.main(args);

        System.out.println("\n=== ALL TESTS PASSED ===");
    }
}
