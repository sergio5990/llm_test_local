import java.util.Map;

/**
 * Represents a product item with name, price, and quantity.
 */
public class Item {

    private final String name;
    private final double price;
    private final int quantity;

    /**
     * Constructs an Item with the specified name, price, and quantity.
     *
     * @param name      the item's name; if null, defaults to "Unnamed"
     * @param price     the item's price (must be non-negative)
     * @param quantity  the item's quantity (must be positive)
     * @throws IllegalArgumentException if price is negative or quantity is not positive
     */
    public Item(String name, double price, int quantity) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive: " + quantity);
        }
        this.name = (name != null) ? name : "Unnamed";
        this.price = price;
        this.quantity = quantity;
    }

    /**
     * Constructs an Item from a Map.
     *
     * @param map the source map containing "name", "price", and "quantity" keys
     * @return a new Item instance
     * @throws IllegalArgumentException if required fields are missing or invalid
     */
    public static Item fromMap(Map<String, Object> map) {
        if (map == null) {
            throw new IllegalArgumentException("Map cannot be null");
        }

        String name = (String) map.getOrDefault("name", "Unnamed");
        Number priceNum = (Number) map.get("price");
        Number quantityNum = (Number) map.get("quantity");

        if (priceNum == null) {
            throw new IllegalArgumentException("Missing required field: price");
        }
        if (quantityNum == null) {
            throw new IllegalArgumentException("Missing required field: quantity");
        }

        return new Item(name, priceNum.doubleValue(), quantityNum.intValue());
    }

    /**
     * Returns the item's name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the item's price.
     *
     * @return the price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Returns the item's quantity.
     *
     * @return the quantity
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Calculates the total price for this item (price * quantity).
     *
     * @return the total before discount
     */
    public double getSubtotal() {
        return price * quantity;
    }

    @Override
    public String toString() {
        return "Item{name='" + name + "', price=" + price + ", quantity=" + quantity + "}";
    }
}
