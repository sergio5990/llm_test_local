import java.math.BigDecimal;
import java.util.Objects;

/**
 * Represents a raw input line item with a name, price, and quantity.
 *
 * <p>This is an immutable data transfer object used as input to the
 * data-processing pipeline. All monetary values are represented as
 * {@link BigDecimal} to avoid floating-point rounding errors.</p>
 */
public final class LineItem {

    private final String name;
    private final BigDecimal price;
    private final int quantity;

    /**
     * Constructs a {@code LineItem}.
     *
     * @param name     the name of the item; may be null (defaults to "Unnamed")
     * @param price    the unit price; must be non-negative
     * @param quantity the quantity; must be non-negative
     * @throws IllegalArgumentException if price or quantity is negative
     */
    public LineItem(String name, BigDecimal price, int quantity) {
        if (price == null) {
            throw new IllegalArgumentException("Price must not be null");
        }
        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price must be non-negative, got: " + price);
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity must be non-negative, got: " + quantity);
        }
        this.name = (name != null) ? name : "Unnamed";
        this.price = price;
        this.quantity = quantity;
    }

    /**
     * Returns the item name.
     *
     * @return the name (never null)
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the unit price.
     *
     * @return the price
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * Returns the quantity.
     *
     * @return the quantity
     */
    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return "LineItem{name='" + name + "', price=" + price + ", quantity=" + quantity + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LineItem)) return false;
        LineItem other = (LineItem) o;
        return quantity == other.quantity
                && price.compareTo(other.price) == 0
                && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + price.stripTrailingZeros().hashCode();
        result = 31 * result + quantity;
        return result;
    }
}
