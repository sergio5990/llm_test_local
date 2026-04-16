/**
 * Represents a processed item containing the computed total and category.
 *
 * <p>This is an immutable data transfer object produced by the
 * {@code DataProcessorService} after applying pricing calculations
 * and category classification.</p>
 */
public final class ProcessedItem {

    private final String name;
    private final double total;
    private final String category;

    /**
     * Constructs a {@code ProcessedItem}.
     *
     * @param name     the item name (never null)
     * @param total    the computed total after discount
     * @param category the classification ("expensive" or "cheap")
     */
    public ProcessedItem(String name, double total, String category) {
        if (name == null) {
            throw new IllegalArgumentException("Name must not be null");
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
    public double getTotal() {
        return total;
    }

    /**
     * Returns the category classification.
     *
     * @return the category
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
        if (!(o instanceof ProcessedItem)) return false;
        ProcessedItem other = (ProcessedItem) o;
        return Double.compare(other.total, total) == 0
                && name.equals(other.name)
                && category.equals(other.category);
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        long totalBits = Double.doubleToLongBits(total);
        result = 31 * result + (int) (totalBits ^ (totalBits >>> 32));
        result = 31 * result + category.hashCode();
        return result;
    }
}
