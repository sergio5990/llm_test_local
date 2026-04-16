// File: DataProcessor.java

import java.math.BigDecimal;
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
     * Convenience constructor that creates a {@code DataProcessor} with a custom
     * categorization threshold and a default {@link PriceCalculator}.
     *
     * @param categorizationThreshold the boundary value for categorization;
     *                                totals strictly above this are {@link ItemCategory#EXPENSIVE}
     *                                (must not be {@code null})
     * @throws NullPointerException     if {@code categorizationThreshold} is {@code null}
     * @throws IllegalArgumentException if {@code categorizationThreshold} is negative
     */
    public DataProcessor(BigDecimal categorizationThreshold) {
        this(new PriceCalculator(), new ItemCategorizer(categorizationThreshold));
    }

    /**
     * Creates a {@code DataProcessor} with the supplied collaborators.
     *
     * @param calculator  price calculator (must not be {@code null})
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
     * @param discount discount rate in [0, 1] (must not be {@code null})
     * @return a new list of processed items (never {@code null})
     * @throws NullPointerException     if {@code items} or {@code discount} is {@code null}
     * @throws IllegalArgumentException if {@code discount} is outside [0, 1]
     */
    public List<ProcessedItem> processData(List<Item> items, BigDecimal discount) {
        Objects.requireNonNull(items, "items list must not be null");
        DiscountValidator.validate(discount);

        List<ProcessedItem> result = new ArrayList<>();

        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            if (item == null) {
                LOG.warning("Skipping null item at index " + i);
                continue;
            }
            BigDecimal total = calculator.calculateTotal(item, discount);
            ItemCategory category = categorizer.categorize(total);
            result.add(new ProcessedItem(item.getName(), total, category));
        }

        return result;
    }
}
