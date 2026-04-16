import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Main entry point for the data processing application.
 * This class orchestrates the different services to process data according to specified rules.
 */
public class ImprovedDataProcessor {
    private static final Logger logger = Logger.getLogger(ImprovedDataProcessor.class.getName());
    
    private final ImprovedCalculationService calculationService;
    private final ImprovedDataProcessorService dataProcessorService;
    private final ImprovedIOService ioService;
    
    /**
     * Constructs a new DataProcessor with the required services.
     */
    public ImprovedDataProcessor() {
        this.calculationService = new ImprovedCalculationService();
        this.dataProcessorService = new ImprovedDataProcessorService(calculationService);
        this.ioService = new ImprovedIOService();
    }
    
    /**
     * Main method to run the data processing application.
     *
     * @param args Command-line arguments (not used in this implementation)
     */
    public static void main(String[] args) {
        ImprovedDataProcessor processor = new ImprovedDataProcessor();
        
        try {
            // Create test data and options
            List<Item> data = processor.ioService.createSampleData();
            java.util.Map<String, Object> options = processor.ioService.createOptions();
            
            // Process the data
            List<Item> result = processor.dataProcessorService.processData(data, options);
            
            // Output the results using System.out for final output
            System.out.println("Processing completed. Results:");
            System.out.println(result);
        } catch (Exception e) {
            // Use logger for error output instead of System.err
            logger.log(Level.SEVERE, "Error during processing: ", e);
        }
    }
}