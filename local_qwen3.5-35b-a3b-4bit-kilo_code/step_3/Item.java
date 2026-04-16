import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.Objects;

/**
 * Represents a product item with name, price, and quantity.
 * This is an immutable record class.
 */
public record Item(
    /** The item's name (never null, defaults to "Unnamed" if not provided). */
    String name,

    /** The item's price (must be non-negative). */
    BigDecimal price,

    /** The item's quantity (must be positive). */
    int quantity
) {

    private static final BigDecimal ZERO = BigDecimal.ZERO;
    private static final int ONE = 1;

    /**
     * Constructs an Item with the specified name, price, and quantity.
     *
     * @param name      the item's name; if null, defaults to "Unnamed"
     * @param price     the item's price (must be non-negative)
     * @param quantity  the item's quantity (must be positive)
     * @throws IllegalArgumentException if price is negative or quantity is not positive
     */
    public Item {
        name = (name != null) ? name : "Unnamed";
        if (price.compareTo(ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive: " + quantity);
        }
    }

    /**
     * Constructs an Item from a Map.
     *
     * @param map the source map containing "name", "price", and "quantity" keys
     * @return a new Item instance
     * @throws IllegalArgumentException if required fields are missing or invalid
     */
    public static Item fromMap(Map<String, Object> map) {
        Objects.requireNonNull(map, "Map cannot be null");

        String name = (String) map.getOrDefault("name", "Unnamed");
        Number priceNum = (Number) map.get("price");
        Number quantityNum = (Number) map.get("quantity");

        if (priceNum == null) {
            throw new IllegalArgumentException("Missing required field: price");
        }
        if (quantityNum == null) {
            throw new IllegalArgumentException("Missing required field: quantity");
        }

        BigDecimal price = new BigDecimal(priceNum.toString());
        int quantity = quantityNum.intValue();

        return new Item(name, price, quantity);
    }

    /**
     * Calculates the total price for this item (price * quantity).
     * The result is rounded to 2 decimal places using HALF_UP rounding.
     *
     * @return the total before discount as BigDecimal
     */
    public BigDecimal getSubtotal() {
        return price.multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String toString() {
        return "Item{name='" + name + "', price=" + price + ", quantity=" + quantity + "}";
    }
}
