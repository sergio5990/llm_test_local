import java.util.*;

/**
 * Represents an item in the input data with its pricing and quantity information.
 */
public class ProductItem {
    private final String name;
    private final double price;
    private final int quantity;

    /**
     * Constructs a new ProductItem.
     *
     * @param name     the name of the product
     * @param price    the unit price of the product
     * @param quantity the quantity of the product
     */
    public ProductItem(String name, double price, int quantity) {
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
    public double getPrice() {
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
