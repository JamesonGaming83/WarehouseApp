import java.util.ArrayList;
/**
 * <h2>Warehouse</h2>
 *
 * <p><b>Problem Statement:</b><br>
 * This class manages an inventory of Tool objects (including subclasses of Tool)
 * using an ArrayList. It supports adding tools to the inventory, locating tools
 * by asset ID, checking tools in and out, and listing tools based on status.
 * </p>
 * 
 * <p><b>Instance Variables:</b></p>
 * <ul>
 *   <li><b>inventory</b> — Stores all Tool objects, including subclasses.</li>
 * </ul>
 *
 * @author Ryan Reeder
 * @version Lab - 16 Final Programming Project
 */
public class Warehouse {
    // instance variables
    private ArrayList<Tool> inventory;

    /**
     * Constructor for objects of class Warehouse.
     * Initializes an empty inventory.
     */
    public Warehouse() {
        inventory = new ArrayList<Tool>();
    }

    /**
     * Adds a Tool (or subclass of Tool) to the warehouse inventory.
     */
    public void addTool(Tool t) {
        inventory.add(t);
    }

    /**
     * Finds and returns a Tool by its asset ID.
     * 
     * @param assetId The unique tool asset ID number
     * @return The matching Tool object
     * @throws ToolNotFoundException If no tool with that ID exists
     */
    public Tool findToolByAsset(int assetID) throws ToolNotFoundException {
        for (Tool t : inventory) {
            if (t.getAsset() == assetID) {
                return t;
            }
        }
        throw new ToolNotFoundException(assetID);
    }

    public Tool findToolByAssetPrint(int assetID) throws ToolNotFoundException {
        for (Tool t : inventory) {
            if (t.getAsset() == assetID) {
                System.out.println();
                System.out.println(t.toString());
                return t;
            }
        }
        throw new ToolNotFoundException(assetID);
    }

    /**
     * Attempts to check out a Tool using its asset ID.
     * 
     * @param assetId The ID of the tool to check out
     * @throws ToolNotFoundException If no tool with the given ID exists
     * @throws ToolAlreadyCheckedOutException If tool is already checked out
     */
    public void checkOutTool(int assetID) throws ToolNotFoundException, ToolAlreadyCheckedOutException {
        Tool t = findToolByAsset(assetID);

        if (t.isCheckedOut()) {
            throw new ToolAlreadyCheckedOutException(t.getName());
        }

        t.toolCheckOut(); // toggle: now checked out
        //System.out.println();
        System.out.println(t.toString());
        System.out.printf("%s is now checked out%n", t.getName());
    }

    /**
     * Attempts to check in a Tool using its asset ID.
     * 
     * @param assetId The ID of the tool to check in
     * @throws ToolNotFoundException If no tool with the given ID exists
     * @throws ToolNotCheckedOutException If the tool is not currently checked out
     */
    public void checkInTool(int assetID) throws ToolNotFoundException, ToolNotCheckedOutException {
        Tool t = findToolByAsset(assetID);

        if (!t.isCheckedOut()) {
            throw new ToolNotCheckedOutException(t.getName());
        }

        t.toolCheckIn(); // toggle: now checked in
        //System.out.println();
        System.out.println(t.toString());
        System.out.printf("%s is now checked in%n", t.getName());
    }

    /**
     * Lists all tools currently in the warehouse inventory.
     */
    public void listAllTools() {
        if (inventory.isEmpty()) {
            System.out.println("No tools in inventory yet.");
            return;
        }
        for (Tool t : inventory) {
            String toolAvailability = t.isCheckedOut()
                ? "Tool is Checked Out"
                : "Tool is Available";
            System.out.printf("Tool Name:%s%nAsset:%d%nTool Availability: %s%n%n", t.getName(), t.getAsset(), toolAvailability);
        }
    }

    /**
     * Lists all tools that are currently available (not checked out).
     */
    public void listAvailableTools() {
        boolean availableTool = false;
        for (Tool t : inventory) {
            if (!t.isCheckedOut()) {
                System.out.printf("Tool Name:%s%n Asset:%d%n %n", t.getName(), t.getAsset());
                availableTool = true;
            }
        }
        if (!availableTool) {
            System.out.println("No tools are currently available.");
        }
    }

    /**
     * Lists all tools that are currently checked out.
     *
     * <p>
     * Prints each checked-out tool's name and asset ID. If none are checked out,
     * a message is printed indicating that no tools are currently checked out.
     * </p>
     */
    public void listCheckedOutTools() {
        boolean availableTool = false;
        for (Tool t : inventory) {
            if (t.isCheckedOut()) {
                System.out.printf("Tool Name:%s%nAsset:%d%n%n", t.getName(), t.getAsset());
                availableTool = true;
            }
        }
        if (!availableTool) {
            System.out.println("No tools are currently checked out.");
        }
    }
}