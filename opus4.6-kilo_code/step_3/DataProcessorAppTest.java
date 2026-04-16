// File: DataProcessorAppTest.java

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Tests for {@link DataProcessorApp}.
 * Captures stdout and verifies the expected output.
 */
public final class DataProcessorAppTest {

    private DataProcessorAppTest() { }

    public static void main(String[] args) {
        testMainProducesExpectedOutput();
        System.out.println("DataProcessorAppTest: ALL PASSED");
    }

    private static void testMainProducesExpectedOutput() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        System.setOut(new PrintStream(baos));
        try {
            DataProcessorApp.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        String output = baos.toString().trim();

        // Verify all four items are present with correct values
        assertTrue(output.contains("name=Laptop"), "testMainProducesExpectedOutput: Laptop name");
        assertTrue(output.contains("total=900.00"), "testMainProducesExpectedOutput: Laptop total");
        assertTrue(output.contains("category=expensive"), "testMainProducesExpectedOutput: Laptop category");

        assertTrue(output.contains("name=Mouse"), "testMainProducesExpectedOutput: Mouse name");
        assertTrue(output.contains("total=45.00"), "testMainProducesExpectedOutput: Mouse total");

        assertTrue(output.contains("name=Unnamed"), "testMainProducesExpectedOutput: Unnamed name");
        assertTrue(output.contains("total=135.00"), "testMainProducesExpectedOutput: Unnamed total");

        assertTrue(output.contains("name=Keyboard"), "testMainProducesExpectedOutput: Keyboard name");
        assertTrue(output.contains("total=72.00"), "testMainProducesExpectedOutput: Keyboard total");
    }

    // --- helpers ---

    private static void assertTrue(boolean condition, String label) {
        if (!condition) {
            throw new AssertionError(label + ": expected true");
        }
    }
}
