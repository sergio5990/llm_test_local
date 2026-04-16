import java.math.BigDecimal;
import java.util.Objects;

/**
 * Represents a processed order item with a name, total price, and category.
 *
 * <p>This is an immutable data-transfer object (DTO) produced by {@link DataProcessor}
 * after validating and calculating the price for each input item.</p>
 */
public class ProcessedItem {

    private final String name;
    private final BigDecimal total;
    private final String category;

    /**
     * Constructs a ProcessedItem.
     *
     * @param name the item name
     * @param total the calculated total price (rounded to 2 decimal places)
     * @param category the price category ("expensive" or "cheap")
     * @throws NullPointerException if any parameter is null
     */
    public ProcessedItem(String name, BigDecimal total, String category) {
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        this.total = Objects.requireNonNull(total, "Total cannot be null");
        this.category = Objects.requireNonNull(category, "Category cannot be null");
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
     * Returns the calculated total price.
     *
     * @return the total, always rounded to 2 decimal places
     */
    public BigDecimal getTotal() {
        return total;
    }

    /**
     * Returns the price category.
     *
     * @return "expensive" if total exceeds the configured threshold, otherwise "cheap"
     */
    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "{name=" + name + ", total=" + total + ", category=" + category + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProcessedItem that = (ProcessedItem) o;
        return name.equals(that.name) && total.equals(that.total) && category.equals(that.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, total, category);
    }
}
