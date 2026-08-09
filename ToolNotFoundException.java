/**
 * Thrown when a tool with a given asset ID cannot be found.
 * 
 * @author Ryan Reeder
 * @version Lab - 16 Final Programming Project
 */
public class ToolNotFoundException extends ToolException {
    /**
     * Creates the exception with a user-friendly message.
     *
     * @param assetId asset ID that could not be found
     */
    public ToolNotFoundException(int assetId) {
        super("Tool with asset ID " + assetId + " was not found in inventory.");
    }
}