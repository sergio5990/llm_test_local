// File: DataProcessorApp.java

import java.util.ArrayList;
import java.util.List;

/**
 * Entry-point application that demonstrates {@link DataProcessor} usage.
 *
 * <p>This class is responsible only for assembling sample data, invoking the
 * processor, and printing results — keeping I/O concerns separate from
 * business logic.</p>
 *
 * @author refactored
 */
public final class DataProcessorApp {

    private DataProcessorApp() {
        // utility class — prevent instantiation
    }

    /**
     * Runs the sample data-processing demo.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        List<Item> data = buildSampleData();
        double discount = 0.1; // 10 %

        DataProcessor processor = new DataProcessor();
        List<ProcessedItem> result = processor.processData(data, discount);

        System.out.println(result);
    }

    /**
     * Builds the hard-coded sample data set used for demonstration.
     *
     * @return a mutable list of sample {@link Item}s
     */
    private static List<Item> buildSampleData() {
        List<Item> data = new ArrayList<>();
        data.add(new Item("Laptop", 1000, 1));
        data.add(new Item("Mouse", 25, 2));
        data.add(new Item("Unnamed", 50, 3));  // originally had no name
        data.add(new Item("Keyboard", 80, 1));
        return data;
    }
}
