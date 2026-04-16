// File: DataProcessor.java

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Processes a list of {@link Item}s by computing discounted totals and
 * assigning price categories, producing a list of {@link ProcessedItem}s.
 *
 * <p>This class delegates calculation to {@link PriceCalculator} and
 * categorisation to {@link ItemCategorizer}.</p>
 *
 * @author refactored
 */
public class DataProcessor {

    private static final Logger LOG = Logger.getLogger(DataProcessor.class.getName());

    private final PriceCalculator calculator;
    private final ItemCategorizer categorizer;

    /**
     * Creates a {@code DataProcessor} with default collaborators
     * (zero-arg {@link PriceCalculator} and default-threshold {@link ItemCategorizer}).
     */
    public DataProcessor() {
        this(new PriceCalculator(), new ItemCategorizer());
    }

    /**
     * Creates a {@code DataProcessor} with the supplied collaborators.
     *
     * @param calculator price calculator (must not be {@code null})
     * @param categorizer item categorizer (must not be {@code null})
     * @throws NullPointerException if any argument is {@code null}
     */
    public DataProcessor(PriceCalculator calculator, ItemCategorizer categorizer) {
        this.calculator = Objects.requireNonNull(calculator, "calculator must not be null");
        this.categorizer = Objects.requireNonNull(categorizer, "categorizer must not be null");
    }

    /**
     * Processes every item in the list, applying the given discount, and returns
     * the resulting {@link ProcessedItem}s.
     *
     * <p>Items that fail validation (e.g. {@code null} entries) are logged at
     * {@link Level#WARNING} and skipped rather than aborting the entire batch.</p>
     *
     * @param items    list of items to process (must not be {@code null})
     * @param discount discount rate in [0, 1]
     * @return a new list of processed items (never {@code null})
     * @throws NullPointerException     if {@code items} is {@code null}
     * @throws IllegalArgumentException if {@code discount} is outside [0, 1]
     */
    public List<ProcessedItem> processData(List<Item> items, double discount) {
        Objects.requireNonNull(items, "items list must not be null");
        if (discount < 0.0 || discount > 1.0) {
            throw new IllegalArgumentException(
                    "discount must be in [0, 1], got: " + discount);
        }

        List<ProcessedItem> result = new ArrayList<>();

        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            if (item == null) {
                LOG.warning("Skipping null item at index " + i);
                continue;
            }
            double total = calculator.calculateTotal(item, discount);
            String category = categorizer.categorize(total);
            result.add(new ProcessedItem(item.getName(), total, category));
        }

        return result;
    }
}
