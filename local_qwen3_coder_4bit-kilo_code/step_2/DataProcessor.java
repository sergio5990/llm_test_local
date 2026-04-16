import java.util.List;
import java.util.Map;

/**
 * Main entry point for the data processing application.
 * This class orchestrates the different services to process data according to specified rules.
 */
public class DataProcessor {
    private final CalculationService calculationService;
    private final DataProcessorService dataProcessorService;
    private final IOService ioService;
    
    /**
     * Constructs a new DataProcessor with the required services.
     */
    public DataProcessor() {
        this.calculationService = new CalculationService();
        this.dataProcessorService = new DataProcessorService(calculationService);
        this.ioService = new IOService();
    }
    
    /**
     * Main method to run the data processing application.
     *
     * @param args Command-line arguments (not used in this implementation)
     */
    public static void main(String[] args) {
        DataProcessor processor = new DataProcessor();
        
        try {
            // Create test data and options
            List<Map<String, Object>> data = processor.ioService.createSampleData();
            Map<String, Object> options = processor.ioService.createOptions();
            
            // Process the data
            List<Map<String, Object>> result = processor.dataProcessorService.processData(data, options);
            
            // Output the results using System.out for final output
            System.out.println("Processing completed. Results:");
            System.out.println(result);
        } catch (Exception e) {
            // Use System.err for error output
            System.err.println("Error during processing: " + e.getMessage());
            e.printStackTrace();
        }
    }
}