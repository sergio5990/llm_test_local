// File: PriceCalculator.java

/**
 * Stateless service that computes the discounted total for an {@link Item}.
 *
 * <p>Formula: {@code price × quantity × (1 − discount)}</p>
 *
 * @author refactored
 */
public final class PriceCalculator {

    /**
     * Computes the total price for the given item after applying a discount.
     *
     * @param item     the line item (must not be {@code null})
     * @param discount discount rate in the range [0, 1] (e.g. 0.1 = 10 %)
     * @return the discounted total (&ge; 0)
     * @throws NullPointerException     if {@code item} is {@code null}
     * @throws IllegalArgumentException if {@code discount} is outside [0, 1]
     */
    public double calculateTotal(Item item, double discount) {
        if (item == null) {
            throw new NullPointerException("item must not be null");
        }
        if (discount < 0.0 || discount > 1.0) {
            throw new IllegalArgumentException(
                    "discount must be in [0, 1], got: " + discount);
        }
        return item.getPrice() * item.getQuantity() * (1.0 - discount);
    }
}
