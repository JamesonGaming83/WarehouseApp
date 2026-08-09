/**
 * Generic exception related to tool operations in the warehouse.
 * 
 * @author Ryan Reeder
 * @version Lab - 16 Final Programming Project
 */
public class ToolException extends Exception {
    /**
     * Creates the exception with a user-friendly message.
     *
     * @param name tool name used in the message
     */
    public ToolException(String message) {
        super(message);
    }
}