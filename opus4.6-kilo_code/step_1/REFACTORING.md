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

---

## 2. Refactored Code

### `Item.java` — domain model

```java
// File: Item.java

import java.util.Objects;

/**
 * Immutable value object representing a line item with a name, unit price, and quantity.
 */
public final class Item {

    private final String name;
    private final double price;
    private final int quantity;

    /**
     * Creates a new {@code Item}.
     *
     * @param name     display name (must not be {@code null})
     * @param price    unit price (must be ≥ 0)
     * @param quantity number of units (must be ≥ 0)
     * @throws IllegalArgumentException if {@code price} or {@code quantity} is negative
     * @throws NullPointerException     if {@code name} is {@code null}
     */
    public Item(String name, double price, int quantity) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        if (price < 0) throw new IllegalArgumentException("price must be >= 0, got: " + price);
        if (quantity < 0) throw new IllegalArgumentException("quantity must be >= 0, got: " + quantity);
        this.price = price;
        this.quantity = quantity;
    }

    public String getName()  { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    @Override public String toString() {
        return "Item{name='" + name + "', price=" + price + ", quantity=" + quantity + '}';
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Item)) return false;
        Item item = (Item) o;
        return Double.compare(item.price, price) == 0
                && quantity == item.quantity && name.equals(item.name);
    }

    @Override public int hashCode() { return Objects.hash(name, price, quantity); }
}
```

### `ProcessedItem.java` — result model

```java
// File: ProcessedItem.java

import java.util.Objects;

/**
 * Immutable value object representing the result of processing an {@link Item}.
 */
public final class ProcessedItem {

    private final String name;
    private final double total;
    private final String category;

    /**
     * @param name     display name (must not be {@code null})
     * @param total    computed total after discount (≥ 0)
     * @param category price category label (must not be {@code null})
     * @throws NullPointerException     if {@code name} or {@code category} is {@code null}
     * @throws IllegalArgumentException if {@code total} is negative
     */
    public ProcessedItem(String name, double total, String category) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.category = Objects.requireNonNull(category, "category must not be null");
        if (total < 0) throw new IllegalArgumentException("total must be >= 0, got: " + total);
        this.total = total;
    }

    public String getName()     { return name; }
    public double getTotal()    { return total; }
    public String getCategory() { return category; }

    @Override public String toString() {
        return "{name=" + name + ", total=" + total + ", category=" + category + '}';
    }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProcessedItem)) return false;
        ProcessedItem that = (ProcessedItem) o;
        return Double.compare(that.total, total) == 0
                && name.equals(that.name) && category.equals(that.category);
    }

    @Override public int hashCode() { return Objects.hash(name, total, category); }
}
```

### `PriceCalculator.java` — calculation logic

```java
// File: PriceCalculator.java

/**
 * Stateless service that computes the discounted total for an {@link Item}.
 * Formula: price × quantity × (1 − discount)
 */
public final class PriceCalculator {

    /**
     * @param item     the line item (must not be {@code null})
     * @param discount discount rate in [0, 1]
     * @return the discounted total (≥ 0)
     * @throws NullPointerException     if {@code item} is {@code null}
     * @throws IllegalArgumentException if {@code discount} is outside [0, 1]
     */
    public double calculateTotal(Item item, double discount) {
        if (item == null) throw new NullPointerException("item must not be null");
        if (discount < 0.0 || discount > 1.0)
            throw new IllegalArgumentException("discount must be in [0, 1], got: " + discount);
        return item.getPrice() * item.getQuantity() * (1.0 - discount);
    }
}
```

### `ItemCategorizer.java` — categorisation logic

```java
// File: ItemCategorizer.java

/**
 * Assigns a price category ("expensive" / "cheap") based on a configurable threshold.
 */
public final class ItemCategorizer {

    private static final double DEFAULT_THRESHOLD = 100.0;
    private final double threshold;

    /** Uses the default threshold of 100. */
    public ItemCategorizer() { this(DEFAULT_THRESHOLD); }

    /**
     * @param threshold boundary value; totals strictly above this are "expensive"
     * @throws IllegalArgumentException if {@code threshold} is negative
     */
    public ItemCategorizer(double threshold) {
        if (threshold < 0) throw new IllegalArgumentException("threshold must be >= 0, got: " + threshold);
        this.threshold = threshold;
    }

    /**
     * @param total computed total (≥ 0)
     * @return "expensive" if total > threshold, otherwise "cheap"
     */
    public String categorize(double total) {
        return total > threshold ? "expensive" : "cheap";
    }
}
```

### `DataProcessor.java` — orchestrator

```java
// File: DataProcessor.java

import java.util.*;
import java.util.logging.*;

/**
 * Processes a list of {@link Item}s by computing discounted totals and
 * assigning price categories, producing a list of {@link ProcessedItem}s.
 */
public class DataProcessor {

    private static final Logger LOG = Logger.getLogger(DataProcessor.class.getName());
    private final PriceCalculator calculator;
    private final ItemCategorizer categorizer;

    public DataProcessor() { this(new PriceCalculator(), new ItemCategorizer()); }

    /**
     * @param calculator price calculator (must not be {@code null})
     * @param categorizer item categorizer (must not be {@code null})
     */
    public DataProcessor(PriceCalculator calculator, ItemCategorizer categorizer) {
        this.calculator  = Objects.requireNonNull(calculator,  "calculator must not be null");
        this.categorizer = Objects.requireNonNull(categorizer, "categorizer must not be null");
    }

    /**
     * @param items    list of items to process (must not be {@code null})
     * @param discount discount rate in [0, 1]
     * @return list of processed items (never {@code null})
     * @throws NullPointerException     if {@code items} is {@code null}
     * @throws IllegalArgumentException if {@code discount} is outside [0, 1]
     */
    public List<ProcessedItem> processData(List<Item> items, double discount) {
        Objects.requireNonNull(items, "items list must not be null");
        if (discount < 0.0 || discount > 1.0)
            throw new IllegalArgumentException("discount must be in [0, 1], got: " + discount);

        List<ProcessedItem> result = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            if (item == null) { LOG.warning("Skipping null item at index " + i); continue; }
            double total    = calculator.calculateTotal(item, discount);
            String category = categorizer.categorize(total);
            result.add(new ProcessedItem(item.getName(), total, category));
        }
        return result;
    }
}
```

### `DataProcessorApp.java` — entry point / I/O

```java
// File: DataProcessorApp.java

import java.util.*;

/**
 * Entry-point that assembles sample data, invokes the processor, and prints results.
 */
public final class DataProcessorApp {

    private DataProcessorApp() { }

    public static void main(String[] args) {
        List<Item> data = buildSampleData();
        double discount = 0.1;

        DataProcessor processor = new DataProcessor();
        List<ProcessedItem> result = processor.processData(data, discount);
        System.out.println(result);
    }

    private static List<Item> buildSampleData() {
        List<Item> data = new ArrayList<>();
        data.add(new Item("Laptop",   1000, 1));
        data.add(new Item("Mouse",      25, 2));
        data.add(new Item("Unnamed",    50, 3));   // originally had no name
        data.add(new Item("Keyboard",   80, 1));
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
| Moved `main` to `DataProcessorApp` | Separates I/O / wiring from business logic. |
| Constructor injection in `DataProcessor` | Enables unit testing with mocks/stubs. |

### Error-handling strategy

| Situation | Original behaviour | New behaviour |
|-----------|--------------------|---------------|
| `null` items list | `NullPointerException` (no message) | Explicit `NullPointerException` with message |
| `null` item in list | Silent skip via `System.out.println` | `LOG.warning(...)` + skip (graceful degradation) |
| Missing price/quantity | Silent skip | Impossible — `Item` constructor requires both |
| Invalid discount (< 0 or > 1) | Silently produces wrong totals | `IllegalArgumentException` thrown early |
| Negative price or quantity | Silently accepted | `IllegalArgumentException` in `Item` constructor |
| `null` name | Stored as `null` | `NullPointerException` in `Item` constructor; caller must supply `"Unnamed"` explicitly |

All `System.out.println` / `System.err.println` error messages have been replaced with either:
- **Fail-fast exceptions** (`IllegalArgumentException`, `NullPointerException`) for programming errors, or
- **`java.util.logging`** warnings for recoverable situations (null entries in a batch).

### Behaviour preservation

Running `DataProcessorApp.main` produces the same four output records with identical totals and categories as the original code:

```
[{name=Laptop, total=900.0, category=expensive},
 {name=Mouse, total=45.0, category=cheap},
 {name=Unnamed, total=135.0, category=expensive},
 {name=Keyboard, total=72.0, category=cheap}]
```
