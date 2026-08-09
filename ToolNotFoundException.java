/**
 * Thrown when a tool with a given asset ID cannot be found.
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
