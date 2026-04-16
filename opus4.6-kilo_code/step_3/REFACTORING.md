# DataProcessor Refactoring

## 1. Analysis of Original Problems

| # | Problem | Severity |
|---|---------|----------|
| 1 | **Monolithic method** — calculation, categorisation, data mapping, and I/O all live in one 30-line method. | Design |
| 2 | **Stringly-typed data** — `Map<String, Object>` used instead of domain objects; every access requires casting and key-string literals. | Design / Safety |
| 3 | **Silent data loss** — items missing `price` or `quantity` are silently skipped via `System.out.println` instead of signalling an error. | Bug |
| 4 | **Null-pointer risk** — `data` parameter is never null-checked; a `null` list causes an NPE with no useful message. | Bug |
| 5 | **ClassCastException risk** — values are cast to `Number` without checking; a non-numeric value crashes at runtime. | Bug |
| 6 | **No discount validation** — a discount > 1.0 or < 0.0 silently produces negative or inflated totals. | Bug |
| 7 | **No Javadoc** — zero documentation on the public API. | Style |
| 8 | **I/O mixed with logic** — `main` builds data *and* processes it in the same class. | Design |
| 9 | **`double` for monetary values** — IEEE 754 floating-point cannot represent all decimal fractions exactly, leading to rounding errors in price calculations. | Bug / Design |
| 10 | **Duplicate discount validation** — discount range check duplicated in both `DataProcessor` and `PriceCalculator`, risking inconsistency on change. | Design |
| 11 | **Stringly-typed categories** — `"expensive"` / `"cheap"` are raw strings; typos compile silently and are only caught at runtime. | Design / Safety |

---

## 2. Refactored Code

### `Item.java` — domain model

```java
// File: Item.java

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Immutable value object representing a line item with a name, unit price, and quantity.
 *
 * @author refactored
 */
public final class Item {

    private final String name;
    private final BigDecimal price;
    private final int quantity;

    /**
     * Creates a new {@code Item}.
     *
     * @param name     display name (must not be {@code null})
     * @param price    unit price (must not be {@code null} and must be &ge; 0)
     * @param quantity number of units (must be &ge; 0)
     * @throws IllegalArgumentException if {@code price} is negative or {@code quantity} is negative
     * @throws NullPointerException     if {@code name} or {@code price} is {@code null}
     */
    public Item(String name, BigDecimal price, int quantity) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        Objects.requireNonNull(price, "price must not be null");
        if (price.signum() < 0) {
            throw new IllegalArgumentException("price must be >= 0, got: " + price);
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("quantity must be >= 0, got: " + quantity);
        }
        this.price = price;
        this.quantity = quantity;
    }

    public String getName()       { return name; }
    public BigDecimal getPrice()  { return price; }
    public int getQuantity()      { return quantity; }

    @Override
    public String toString() {
        return "Item{name='" + name + "', price=" + price + ", quantity=" + quantity + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Item)) return false;
        Item item = (Item) o;
        return quantity == item.quantity
                && price.compareTo(item.price) == 0
                && name.equals(item.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price.stripTrailingZeros(), quantity);
    }
}
```

### `ProcessedItem.java` — result model

```java
// File: ProcessedItem.java

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Immutable value object representing the result of processing an {@link Item}:
 * a computed total and an assigned price category.
 *
 * @author refactored
 */
public final class ProcessedItem {

    private final String name;
    private final BigDecimal total;
    private final ItemCategory category;

    /**
     * Creates a new {@code ProcessedItem}.
     *
     * @param name     display name (must not be {@code null})
     * @param total    computed total after discount (&ge; 0, must not be {@code null})
     * @param category price category (must not be {@code null})
     * @throws NullPointerException     if any argument is {@code null}
     * @throws IllegalArgumentException if {@code total} is negative
     */
    public ProcessedItem(String name, BigDecimal total, ItemCategory category) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.category = Objects.requireNonNull(category, "category must not be null");
        Objects.requireNonNull(total, "total must not be null");
        if (total.signum() < 0) {
            throw new IllegalArgumentException("total must be >= 0, got: " + total);
        }
        this.total = total;
    }

    public String getName()          { return name; }
    public BigDecimal getTotal()     { return total; }
    public ItemCategory getCategory() { return category; }

    @Override
    public String toString() {
        return "{name=" + name + ", total=" + total + ", category=" + category + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProcessedItem)) return false;
        ProcessedItem that = (ProcessedItem) o;
        return total.compareTo(that.total) == 0
                && name.equals(that.name)
                && category == that.category;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, total.stripTrailingZeros(), category);
    }
}
```

### `ItemCategory.java` — category enum

```java
// File: ItemCategory.java

/**
 * Price category assigned to a processed item based on its computed total.
 *
 * @author refactored
 */
public enum ItemCategory {

    /** Total is at or below the categorization threshold. */
    CHEAP("cheap"),

    /** Total is strictly above the categorization threshold. */
    EXPENSIVE("expensive");

    private final String label;

    ItemCategory(String label) {
        this.label = label;
    }

    /**
     * Returns the human-readable label for this category.
     *
     * @return lowercase category label (e.g. {@code "cheap"} or {@code "expensive"})
     */
    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
```

### `DiscountValidator.java` — shared validation utility

```java
// File: DiscountValidator.java

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Shared validation utility for discount rates.
 *
 * <p>A valid discount is a {@link BigDecimal} in the range [0, 1] inclusive.</p>
 *
 * @author refactored
 */
public final class DiscountValidator {

    private static final BigDecimal MIN_DISCOUNT = BigDecimal.ZERO;
    private static final BigDecimal MAX_DISCOUNT = BigDecimal.ONE;

    private DiscountValidator() {
        // utility class — prevent instantiation
    }

    /**
     * Validates that the given discount is in the range [0, 1].
     *
     * @param discount the discount rate to validate (must not be {@code null})
     * @throws NullPointerException     if {@code discount} is {@code null}
     * @throws IllegalArgumentException if {@code discount} is outside [0, 1]
     */
    public static void validate(BigDecimal discount) {
        Objects.requireNonNull(discount, "discount must not be null");
        if (discount.compareTo(MIN_DISCOUNT) < 0 || discount.compareTo(MAX_DISCOUNT) > 0) {
            throw new IllegalArgumentException(
                    "discount must be in [0, 1], got: " + discount);
        }
    }
}
```

### `PriceCalculator.java` — calculation logic

```java
// File: PriceCalculator.java

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * Stateless service that computes the discounted total for an {@link Item}.
 *
 * <p>Formula: {@code price × quantity × (1 − discount)}</p>
 *
 * @author refactored
 */
public final class PriceCalculator {

    /** Scale used for monetary rounding. */
    private static final int MONETARY_SCALE = 2;

    /**
     * Computes the total price for the given item after applying a discount.
     *
     * @param item     the line item (must not be {@code null})
     * @param discount discount rate in the range [0, 1] (e.g. 0.1 = 10 %), must not be {@code null}
     * @return the discounted total (&ge; 0), rounded to 2 decimal places using {@link RoundingMode#HALF_UP}
     * @throws NullPointerException     if {@code item} or {@code discount} is {@code null}
     * @throws IllegalArgumentException if {@code discount} is outside [0, 1]
     */
    public BigDecimal calculateTotal(Item item, BigDecimal discount) {
        Objects.requireNonNull(item, "item must not be null");
        DiscountValidator.validate(discount);

        return item.getPrice()
                .multiply(BigDecimal.valueOf(item.getQuantity()))
                .multiply(BigDecimal.ONE.subtract(discount))
                .setScale(MONETARY_SCALE, RoundingMode.HALF_UP);
    }
}
```

### `ItemCategorizer.java` — categorisation logic

```java
// File: ItemCategorizer.java

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Stateless service that assigns a price category to a computed total.
 *
 * <p>Current rule: totals above the configurable threshold are labelled
 * {@link ItemCategory#EXPENSIVE}; all others are labelled {@link ItemCategory#CHEAP}.</p>
 *
 * @author refactored
 */
public final class ItemCategorizer {

    /** Default threshold that separates "cheap" from "expensive". */
    private static final BigDecimal DEFAULT_THRESHOLD = new BigDecimal("100.00");

    private final BigDecimal threshold;

    /** Creates a categorizer with the default threshold (100). */
    public ItemCategorizer() { this(DEFAULT_THRESHOLD); }

    /**
     * Creates a categorizer with a custom threshold.
     *
     * @param threshold the boundary value; totals strictly above this are
     *                  {@link ItemCategory#EXPENSIVE} (must not be {@code null})
     * @throws NullPointerException     if {@code threshold} is {@code null}
     * @throws IllegalArgumentException if {@code threshold} is negative
     */
    public ItemCategorizer(BigDecimal threshold) {
        Objects.requireNonNull(threshold, "threshold must not be null");
        if (threshold.signum() < 0) {
            throw new IllegalArgumentException("threshold must be >= 0, got: " + threshold);
        }
        this.threshold = threshold;
    }

    /** Returns the threshold used by this categorizer. */
    public BigDecimal getThreshold() { return threshold; }

    /**
     * Returns a category for the given total.
     *
     * @param total the computed total (&ge; 0, must not be {@code null})
     * @return {@link ItemCategory#EXPENSIVE} if {@code total > threshold},
     *         otherwise {@link ItemCategory#CHEAP}
     * @throws NullPointerException if {@code total} is {@code null}
     */
    public ItemCategory categorize(BigDecimal total) {
        Objects.requireNonNull(total, "total must not be null");
        return total.compareTo(threshold) > 0 ? ItemCategory.EXPENSIVE : ItemCategory.CHEAP;
    }
}
```

### `DataProcessor.java` — orchestrator

```java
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

    /** Creates a processor with default collaborators (default threshold = 100). */
    public DataProcessor() {
        this(new PriceCalculator(), new ItemCategorizer());
    }

    /**
     * Convenience constructor that creates a processor with a custom categorization
     * threshold and a default {@link PriceCalculator}.
     *
     * @param categorizationThreshold the boundary value for categorization
     *                                (must not be {@code null})
     * @throws NullPointerException     if {@code categorizationThreshold} is {@code null}
     * @throws IllegalArgumentException if {@code categorizationThreshold} is negative
     */
    public DataProcessor(BigDecimal categorizationThreshold) {
        this(new PriceCalculator(), new ItemCategorizer(categorizationThreshold));
    }

    /**
     * Creates a processor with the supplied collaborators.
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
```

### `DataProcessorApp.java` — entry point / I/O

```java
// File: DataProcessorApp.java

import java.math.BigDecimal;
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
        BigDecimal discount = new BigDecimal("0.1"); // 10 %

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
        data.add(new Item("Laptop",   new BigDecimal("1000"), 1));
        data.add(new Item("Mouse",    new BigDecimal("25"),   2));
        data.add(new Item("Unnamed",  new BigDecimal("50"),   3));  // originally had no name
        data.add(new Item("Keyboard", new BigDecimal("80"),   1));
        return data;
    }
}
```

---

## 3. Key Changes & Error-Handling Strategy

### Structural changes

| Change | Rationale |
|--------|-----------|
| Replaced `Map<String, Object>` with typed `Item` / `ProcessedItem` | Eliminates `ClassCastException`, missing-key bugs, and stringly-typed access. |
| Extracted `PriceCalculator` | Single-responsibility; independently testable calculation. |
| Extracted `ItemCategorizer` | Threshold is now configurable; categorisation logic is isolated. |
| Extracted `DiscountValidator` | Single source of truth for discount validation; eliminates duplication between `DataProcessor` and `PriceCalculator`. |
| Introduced `ItemCategory` enum | Replaces raw `"expensive"` / `"cheap"` strings with type-safe enum constants; compile-time safety. |
| Moved `main` to `DataProcessorApp` | Separates I/O / wiring from business logic. |
| Constructor injection in `DataProcessor` | Enables unit testing with mocks/stubs. |
| Convenience constructor `DataProcessor(BigDecimal)` | Allows quick setup with a custom categorization threshold. |
| Replaced `double` with `BigDecimal` | Eliminates IEEE 754 rounding errors in monetary calculations; results are rounded to 2 decimal places using `HALF_UP`. |

### Error-handling strategy

| Situation | Original behaviour | New behaviour |
|-----------|--------------------|---------------|
| `null` items list | `NullPointerException` (no message) | Explicit `NullPointerException` with message |
| `null` item in list | Silent skip via `System.out.println` | `LOG.warning(...)` + skip (graceful degradation) |
| Missing price/quantity | Silent skip | Impossible — `Item` constructor requires both |
| Invalid discount (< 0 or > 1) | Silently produces wrong totals | `IllegalArgumentException` thrown early via `DiscountValidator` |
| Negative price or quantity | Silently accepted | `IllegalArgumentException` in `Item` constructor |
| `null` name | Stored as `null` | `NullPointerException` in `Item` constructor; caller must supply `"Unnamed"` explicitly |
| `null` price / discount / threshold | N/A (was `double`) | `NullPointerException` with descriptive message |
| Floating-point rounding errors | Silent accumulation | Eliminated — `BigDecimal` with explicit scale and `RoundingMode.HALF_UP` |
| Invalid category string | Typo compiles silently | Impossible — `ItemCategory` enum enforces valid values at compile time |

All `System.out.println` / `System.err.println` error messages have been replaced with either:
- **Fail-fast exceptions** (`IllegalArgumentException`, `NullPointerException`) for programming errors, or
- **`java.util.logging`** warnings for recoverable situations (null entries in a batch).

### Behaviour preservation

Running `DataProcessorApp.main` produces the same four output records with identical totals and categories as the original code:

```
[{name=Laptop, total=900.00, category=expensive},
 {name=Mouse, total=45.00, category=cheap},
 {name=Unnamed, total=135.00, category=expensive},
 {name=Keyboard, total=72.00, category=cheap}]
```

---

## 4. Tests

All classes are tested without external dependencies using simple `main`-method test classes.
Run all tests with: `javac *.java && java AllTests`

| Test class | Covers |
|------------|--------|
| `ItemTest` | Construction, validation, getters, `equals`/`hashCode`, `toString` |
| `ProcessedItemTest` | Construction, validation, getters, `equals`/`hashCode`, `toString` |
| `ItemCategoryTest` | Enum labels, `toString`, `values()`, `valueOf()` |
| `DiscountValidatorTest` | Valid boundaries (0, 0.5, 1), null, negative, above-one |
| `PriceCalculatorTest` | Basic calculation, zero/full discount, zero price/quantity, rounding, null/invalid inputs |
| `ItemCategorizerTest` | Default threshold, custom threshold, boundary values, null/negative threshold |
| `DataProcessorTest` | All constructors, basic processing, empty list, null item skipping, discount edge cases, categorization |
| `DataProcessorAppTest` | Captures stdout and verifies all four items appear with correct values |
