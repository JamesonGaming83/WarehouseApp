/**
 * Thrown when trying to check out a tool that is already checked out.
 *
 * @author Ryan Reeder
 * @version Lab - 16 Final Programming Project
 */
public class ToolAlreadyCheckedOutException extends ToolException {
    /**
     * Creates the exception with a user-friendly message.
     *
     * @param name tool name used in the message
     */
    public ToolAlreadyCheckedOutException(String name) {
        super(String.format("%s is currently checked out.", name));
    }
}