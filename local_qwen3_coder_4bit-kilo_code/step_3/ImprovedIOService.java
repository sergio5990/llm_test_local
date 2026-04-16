import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service class for handling input/output operations.
 * This class manages the creation of test data and output formatting.
 */
public class ImprovedIOService {
    
    /**
     * Creates a sample list of data items for testing purposes.
     * 
     * @return A list of test data items with name, price, and quantity information
     */
    public List<Item> createSampleData() {
        List<Item> data = new ArrayList<>();
        
        Item item1 = new Item("Laptop", 1000, 1);
        data.add(item1);
        
        Item item2 = new Item("Mouse", 25, 2);
        data.add(item2);
        
        Item item3 = new Item("Keyboard", 80, 1);
        data.add(item3);
        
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