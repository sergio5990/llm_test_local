import java.math.BigDecimal;

/**
 * Represents an item in the input data with its pricing and quantity information.
 */
public class ProductItem {
    private final String name;
    private final BigDecimal price;
    private final int quantity;

    /**
     * Constructs a new ProductItem.
     *
     * @param name     the name of the product
     * @param price    the unit price of the product
     * @param quantity the quantity of the product
     * @throws IllegalArgumentException if price is negative or quantity is non-positive
     */
    public ProductItem(String name, BigDecimal price, int quantity) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be null or negative");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        this.name = name;
        this.price = price;
        this.quantity = quantity;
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
     * Gets the unit price of the product.
     *
     * @return the unit price
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * Gets the quantity of the product.
     *
     * @return the quantity
     */
    public int getQuantity() {
        return quantity;
    }
}
