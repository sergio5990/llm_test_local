/**
 * Represents a raw input line item with a name, price, and quantity.
 *
 * <p>This is an immutable data transfer object used as input to the
 * data-processing pipeline.</p>
 */
public final class LineItem {

    private final String name;
    private final double price;
    private final int quantity;

    /**
     * Constructs a {@code LineItem}.
     *
     * @param name     the name of the item; may be null (defaults to "Unnamed")
     * @param price    the unit price; must be non-negative
     * @param quantity the quantity; must be non-negative
     * @throws IllegalArgumentException if price or quantity is negative
     */
    public LineItem(String name, double price, int quantity) {
        if (price < 0) {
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
    public double getPrice() {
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
        return Double.compare(other.price, price) == 0
                && quantity == other.quantity
                && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        long priceBits = Double.doubleToLongBits(price);
        result = 31 * result + (int) (priceBits ^ (priceBits >>> 32));
        result = 31 * result + quantity;
        return result;
    }
}
