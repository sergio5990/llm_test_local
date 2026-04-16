import java.math.BigDecimal;
import java.util.Map;

/**
 * Service responsible for categorizing data items based on their total value.
 */
public class BigDecimalDataCategorizer {
    
    /**
     * Categorizes an item based on its total value.
     *
     * @param total The calculated total of the item
     * @param expensiveThreshold The threshold above which items are considered expensive
     * @return Category.EXPENSIVE if total > expensiveThreshold, Category.CHEAP otherwise
     */
    public Category categorize(BigDecimal total, BigDecimal expensiveThreshold) {
        if (total == null) {
            throw new IllegalArgumentException("Total cannot be null");
        }
        if (expensiveThreshold == null) {
            throw new IllegalArgumentException("Expensive threshold cannot be null");
        }
        
        return total.compareTo(expensiveThreshold) > 0 ? Category.EXPENSIVE : Category.CHEAP;
    }
}
