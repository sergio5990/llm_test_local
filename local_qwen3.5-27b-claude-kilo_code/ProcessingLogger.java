import java.util.logging.ConsoleHandler;
import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/**
 * Utility class providing logging functionality for data processing operations.
 * Replaces System.out/System.err calls with proper Java Util Logging.
 */
public class ProcessingLogger {
    
    private static final Logger logger = Logger.getLogger(ProcessingLogger.class.getName());
    
    static {
        // Configure logger if not already configured
        if (logger.getHandlers().length == 0) {
            ConsoleHandler handler = new ConsoleHandler();
            handler.setFormatter(new Formatter() {
                @Override
                public String format(LogRecord record) {
                    return String.format("[%s] %s - %s%n", 
                            record.getLevel(),
                            record.getSourceClassName(),
                            record.getMessage());
                }
            });
            handler.setLevel(Level.ALL);
            logger.addHandler(handler);
            logger.setUseParentHandlers(false);
        }
    }
    
    /**
     * Logs an informational message about a skipped item.
     *
     * @param item The item that was skipped (as a string representation)
     */
    public void logSkippedItem(String item) {
        logger.info("Skipping item: " + item);
    }
    
    /**
     * Logs a warning about an invalid item with the reason.
     *
     * @param item  The item that failed validation
     * @param reason The reason for skipping the item
     */
    public void logInvalidItem(String item, String reason) {
        logger.warning("Invalid item skipped: " + item + " - Reason: " + reason);
    }
    
    /**
     * Logs the start of a processing operation.
     *
     * @param itemCount The number of items to be processed
     */
    public void logProcessingStart(int itemCount) {
        logger.info("Starting data processing for " + itemCount + " items");
    }
    
    /**
     * Logs the completion of a processing operation.
     *
     * @param processedCount The number of items successfully processed
     * @param skippedCount   The number of items that were skipped
     */
    public void logProcessingComplete(int processedCount, int skippedCount) {
        logger.info("Data processing complete: " + processedCount + " processed, " + skippedCount + " skipped");
    }
}
