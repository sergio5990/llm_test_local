/**
 * Processes a list of data items, validating each and calculating pricing.
 * <p>
 * Validates items using {@link DataValidator}, calculates total and category
 * using {@link PricingCalculator}, and collects results.
 * </p>
 */
public class DataProcessor {
    /**
     * Processes the given data with optional options.
     * @param data list of items to process, must not be null
     * @param options processing options, may be null
     * @return list of processed items with total and category
     * @throws ProcessorException if validation fails or processing encounters an error
     */
    public List<Map<String, Object>> processData(List<Map<String, Object>> data, Map<String, Object> options) throws ProcessorException {
        if (data == null) {
            throw new ProcessorException("Data list cannot be null.");
        }
        if (options == null) {
            options = new java.util.HashMap<>();
        }
        List<Map<String, Object>> result = new java.util.ArrayList<>();
        for (Map<String, Object> item : data) {
            // Validate required fields
            DataValidator.validate(item);
            double price = ((Number) item.get("price")).doubleValue();
            int quantity = ((Number) item.get("quantity")).intValue();
            Double discount = options.containsKey("discount") ? ((Number) options.get("discount")).doubleValue() : 0.0;
            java.util.Map<String, Object> calculated = PricingCalculator.calculate(price, quantity, discount);
            String name = (item.get("name") != null) ? item.get("name").toString() : "Unnamed";
            calculated.put("name", name);
            result.add(calculated);
        }
        return result;
    }

    /**
     * Entry point for testing the processor.
     * @param args command line arguments, not used
     */
    public static void main(String[] args) {
        // Example usage can be added here if needed
    }
}