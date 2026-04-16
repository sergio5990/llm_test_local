// File: ProcessedItem.java

import java.util.Objects;

/**
 * Immutable value object representing the result of processing an {@link Item}:
 * a computed total and an assigned price category.
 *
 * @author refactored
 */
public final class ProcessedItem {

    private final String name;
    private final double total;
    private final String category;

    /**
     * Creates a new {@code ProcessedItem}.
     *
     * @param name     display name (must not be {@code null})
     * @param total    computed total after discount (&ge; 0)
     * @param category price category label (must not be {@code null})
     * @throws NullPointerException     if {@code name} or {@code category} is {@code null}
     * @throws IllegalArgumentException if {@code total} is negative
     */
    public ProcessedItem(String name, double total, String category) {
        this.name = Objects.requireNonNull(name, "name must not be null");
        this.category = Objects.requireNonNull(category, "category must not be null");
        if (total < 0) {
            throw new IllegalArgumentException("total must be >= 0, got: " + total);
        }
        this.total = total;
    }

    /**
     * Returns the display name.
     *
     * @return non-null item name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the computed total (price &times; quantity &times; (1 &minus; discount)).
     *
     * @return total (&ge; 0)
     */
    public double getTotal() {
        return total;
    }

    /**
     * Returns the price category (e.g. "expensive" or "cheap").
     *
     * @return non-null category label
     */
    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "{name=" + name + ", total=" + total + ", category=" + category + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProcessedItem)) return false;
        ProcessedItem that = (ProcessedItem) o;
        return Double.compare(that.total, total) == 0
                && name.equals(that.name)
                && category.equals(that.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, total, category);
    }
}
