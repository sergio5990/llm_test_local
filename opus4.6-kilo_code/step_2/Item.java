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

    /**
     * Returns the display name of this item.
     *
     * @return non-null item name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the unit price.
     *
     * @return unit price (&ge; 0), never {@code null}
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * Returns the quantity.
     *
     * @return quantity (&ge; 0)
     */
    public int getQuantity() {
        return quantity;
    }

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
