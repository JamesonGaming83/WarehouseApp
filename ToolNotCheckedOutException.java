
/**
 * Thrown when trying to check in a tool that is not currently checked out.
 *
 * @author Ryan Reeder
 * @version Lab - 16 Final Programming Project
 */
public class ToolNotCheckedOutException extends ToolException {
    /**
     * Creates the exception with a user-friendly message.
     *
     * @param name tool name used in the message
     */
    public ToolNotCheckedOutException(String name) {
        super(String.format("%s is already checked in.", name));
    }
}