/**
 * Represents the result of processing a product item.
 */
public class ProcessedResult {
    private final String name;
    private final java.math.BigDecimal total;
    private final String category;

    /**
     * Constructs a new ProcessedResult.
     *
     * @param name     the name of the product
     * @param total    the calculated total price
     * @param category the category assigned to the product based on its total
     */
    public ProcessedResult(String name, java.math.BigDecimal total, String category) {
        this.name = name;
        this.total = total;
        this.category = category;
    }

    /**
     * Gets the name of the product.
     *
     * @return the product name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the calculated total price.
     *
     * @return the total price
     */
    public java.math.BigDecimal getTotal() {
        return total;
    }

    /**
     * Gets the category of the product.
     *
     * @return the product category
     */
    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "ProcessedResult{" +
                "name='" + name + '\'' +
                ", total=" + total +
                ", category='" + category + '\'' +
                '}';
    }
}
