import java.math.BigDecimal;
import java.util.Objects;

/**
 * Represents a processed item containing the computed total and category.
 *
 * <p>This is an immutable data transfer object produced by the
 * {@code DataProcessorService} after applying pricing calculations
 * and category classification. All monetary values are represented as
 * {@link BigDecimal} to avoid floating-point rounding errors.</p>
 */
public final class ProcessedItem {

    private final String name;
    private final BigDecimal total;
    private final ItemCategory category;

    /**
     * Constructs a {@code ProcessedItem}.
     *
     * @param name     the item name (never null)
     * @param total    the computed total after discount
     * @param category the classification
     */
    public ProcessedItem(String name, BigDecimal total, ItemCategory category) {
        if (name == null) {
            throw new IllegalArgumentException("Name must not be null");
        }
        if (total == null) {
            throw new IllegalArgumentException("Total must not be null");
        }
        if (category == null) {
            throw new IllegalArgumentException("Category must not be null");
        }
        this.name = name;
        this.total = total;
        this.category = category;
    }

    /**
     * Returns the item name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the computed total.
     *
     * @return the total
     */
    public BigDecimal getTotal() {
        return total;
    }

    /**
     * Returns the category classification.
     *
     * @return the category
     */
    public ItemCategory getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "{name=" + name + ", total=" + total + ", category=" + category + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProcessedItem)) return false;
        ProcessedItem other = (ProcessedItem) o;
        return total.compareTo(other.total) == 0
                && name.equals(other.name)
                && category == other.category;
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + total.stripTrailingZeros().hashCode();
        result = 31 * result + category.hashCode();
        return result;
    }
}
