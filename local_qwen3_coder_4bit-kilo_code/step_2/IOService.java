import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service class for handling input/output operations.
 * This class manages the creation of test data and output formatting.
 */
public class IOService {
    
    /**
     * Creates a sample list of data items for testing purposes.
     * 
     * @return A list of test data items with name, price, and quantity information
     */
    public List<Map<String, Object>> createSampleData() {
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
        
        return data;
    }
    
    /**
     * Creates processing options with a discount.
     * 
     * @return A map containing the discount option
     */
    public Map<String, Object> createOptions() {
        Map<String, Object> options = new HashMap<>();
        options.put("discount", 0.1);
        return options;
    }
}