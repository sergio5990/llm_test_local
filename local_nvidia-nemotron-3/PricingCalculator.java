/**
 * Calculates the discounted total for an item.
 * <p>
 * The calculation follows: total = price * quantity * (1 - discount).
 * If the resulting total exceeds 100, the category is "expensive",
 * otherwise it is "cheap".
 * </p>
 */
public class PricingCalculator {
    /**
     * Computes the total and category for the given item.
     * @param price the unit price, must be positive
     * @param quantity the quantity purchased, must be positive
     * @param discount the discount factor between 0 and 1, may be null (treated as 0)
     * @return a map containing "total" and "category"
     * @throws ProcessorException if price or quantity is non-positive
     */
    public static java.util.Map<String, Object> calculate(double price, int quantity, Double discount) throws ProcessorException {
        if (price <= 0) {
            throw new ProcessorException("Price must be positive.");
        }
        if (quantity <= 0) {
            throw new ProcessorException("Quantity must be positive.");
        }
        double discountFactor = (discount != null && discount > 0) ? discount : 0.0;
        double total = price * quantity * (1 - discountFactor);
        String category = (total > 100) ? "expensive" : "cheap";
        java.util.Map<String, Object> result = new java.util.HashMap<>();
        result.put("total", total);
        result.put("category", category);
        return result;
    }
}