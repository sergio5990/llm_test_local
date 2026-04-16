import java.math.BigDecimal;
import java.util.*;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 * Main class for testing the data processor functionality.
 */
public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());
    
    /**
     * Main method for testing the data processor functionality.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        DataCalculator calculator = new DataCalculator();
        DataValidator validator = new DataValidator();
        DataProcessor processor = new DataProcessor(calculator, validator);
        List<Map<String, Object>> data = new ArrayList<>();
        
        Map<String, Object> item1 = new HashMap<>();
        item1.put("name", "Laptop");
        item1.put("price", 1000);
        item1.put("quantity", 1);
        data.add(item1);
        
        Map<String, Object> item2 = new HashMap<>();
        item2.put("name", "Mouse");
        item2.put("price", 25);
        item2.put("quantity", 2);
        data.add(item2);
        
        Map<String, Object> item3 = new HashMap<>();
        item3.put("price", 50);
        item3.put("quantity", 3);
        data.add(item3);
        
        Map<String, Object> item4 = new HashMap<>();
        item4.put("name", "Keyboard");
        item4.put("price", 80);
        item4.put("quantity", 1);
        data.add(item4);
        
        Map<String, Object> options = new HashMap<>();
        options.put("discount", 0.1);
        options.put("expensiveThreshold", 100); // Configurable threshold
        
        try {
            List<ProcessedItem> result = processor.processData(data, options);
            System.out.println(result);
        } catch (DataProcessingException e) {
            logger.log(Level.SEVERE, "Error processing data: " + e.getMessage(), e);
        }
    }
}