import java.util.Scanner;
/**
 * <h2>WarehouseApp</h2>
 * <p><b>Problem Statement:</b> 
 * Create a simple warehouse inventory system to track valuable tools and
 * equipment and allow them to be checked out and checked in.
 * </p>
 * 
 * <p><b>Algorithm (main loop):</b></p>
 * <ol>
 *   <li>Create a Warehouse object.</li>
 *   <li>Add some sample Tool objects to the warehouse.</li>
 *   <li>Display a menu of choices to the user.</li>
 *   <li>Read the user's menu choice.</li>
 *   <li>Use a switch statement to:
 *     <ul>
 *       <li>Add a tool to the warehouse.</li>
 *       <li>List all tools.</li>
 *       <li>List available tools.</li>
 *       <li>List checked-out tools.</li>
 *       <li>Check out a tool by tool ID.</li>
 *       <li>Check in a tool by tool ID.</li>
 *       <li>Quit the program.</li>
 *     </ul>
 *   </li>
 *   <li>Repeat the menu until the user chooses to quit.</li>
 * </ol>
 * 
 * @author Ryan Reeder
 * @version Lab - 16 Final Programming Project
 */
public class WarehouseApp {
    /** Shared Warehouse inventory used by all menu actions. */
    private static Warehouse warehouse;

    /**
     * Pre-loads a set of tools into the warehouse inventory.
     */
    public static void preaddTools() {
        // Power Tools (example of polymorphism: PowerTool is a subclass of Tool)
        warehouse.addTool(new PowerTool(1001, "Impact Gun", "Milwaukee", "M18 Fuel", 562731,
                "1/2in cordless impact wrench", 249.99, 
                "Shelf A1", "Power Tools", "Fastening", "Mechanical",
                18, true));

        warehouse.addTool(new PowerTool(1002, "Cordless Drill", "DeWalt", "DCD791", 903432,
                "Brushless compact drill driver", 179.00, 
                "Shelf A2", "Power Tools", "Drilling", "Maintenance", 18, true));

        warehouse.addTool(new PowerTool(1003, "Sawzall", "Milwaukee", "Super Sawzall", 774320,
                "Reciprocating demolition saw", 199.00, 
                "Shelf A3", "Power Tools", "Cutting", "Mechanical", 18, false));

        warehouse.addTool(new PowerTool(1004, "Angle Grinder", "Makita", "9557PB", 447832,
                "4.5in electric grinder", 89.99, 
                "Shelf A4", "Power Tools", null, "Maintenance", 18, true));

        warehouse.addTool(new PowerTool(1005, "Circular Saw", "Bosch", "CS10", 120389,
                "7-1/4in professional circular saw", 149.00, 
                "Shelf A5", "Power Tools", "Cutting", "Carpentry", 18, false));

        // Hand Tools
        warehouse.addTool(new Tool(1006, "Torque Wrench", "Snap-On", "QD2R100", 234908,
                "3/8in drive torque wrench, 5-100 ft-lbs", 320.00, 
                "Drawer B1", "Hand Tools", "Precision", "Mechanical"));

        warehouse.addTool(new Tool(1007, "Socket Set", "Craftsman", "CMMT12039", 834221,
                "57-piece socket + ratchet set", 79.99, 
                "Drawer B2", "Hand Tools", null, "Maintenance"));

        warehouse.addTool(new Tool(1008, "Pliers Set", "Knipex", "00 20 06", 452389,
                "3-piece plier assortment", 99.00, 
                "Drawer B3", "Hand Tools", null, "Electrical"));

        warehouse.addTool(new Tool(1009, "Adjustable Wrench", "Crescent", "AC10CV", 339283,
                "10-inch adjustable wrench", 19.99, 
                "Drawer B4", "Hand Tools", null, "Shop"));

        // Heavy Equipment
        warehouse.addTool(new Tool(1010, "Air Compressor", "Ingersoll Rand", "SS3L3", 280439,
                "60-gallon shop air compressor", 899.00, 
                "Bay C1", "Equipment", "Air Systems", "Mechanical"));

        warehouse.addTool(new Tool(1011, "Welding Machine", "Lincoln Electric", "K2185-1", 678421,
                "MIG welder for steel fabrication", 650.00, 
                "Bay C2", "Equipment", "Welding", "Fabrication"));

        warehouse.addTool(new Tool(1012, "Pipe Threader", "RIDGID", "700 Power Drive", 953201,
                "Electric pipe threading machine", 1299.00, 
                "Bay C3", "Equipment", null, "Plumbing"));

        // Electrical Tools
        warehouse.addTool(new Tool(1013, "Multimeter", "Fluke", "117", 112893,
                "Electrician’s digital multimeter", 219.99, 
                "Shelf D1", "Electrical Tools", "Measurement", "Electrical"));

        warehouse.addTool(new Tool(1014, "Thermal Imager", "Flir", "TG165", 339001,
                "Thermal imaging camera for diagnostics", 349.00, 
                "Shelf D2", "Electrical Tools", null, "Electrical"));

        warehouse.addTool(new Tool(1015, "Wire Crimper", "Klein Tools", "3005CR", 669223,
                "Ratcheting crimper for insulated terminals", 59.99, 
                "Drawer D3", "Electrical Tools", "Crimping", "Electrical"));
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        warehouse = new Warehouse(); // initialize the static field      
        preaddTools(); // preload the sample tools

        int choice;

        do {
            printMenu();
            while (!in.hasNextInt()) {
                System.out.println("Please enter a valid menu number.");
                in.nextLine(); // clear bad input
            }
            choice = in.nextInt();
            in.nextLine(); // clear newline

            switch (choice) {
                case 1:
                    addToolOption(in);
                    break;
                case 2:
                    System.out.printf("%nCatalog of all Tools:%n");
                    warehouse.listAllTools();
                    break;
                case 3:
                    System.out.printf("%nCatalog of all Available Tools:%n");
                    warehouse.listAvailableTools();
                    break;
                case 4:
                    System.out.printf("%nCatalog of all Tools off site:%n");
                    warehouse.listCheckedOutTools();
                    break;
                case 5:
                    findToolByAssetOption(in);
                    break;
                case 6:
                    checkOutToolOption(in);
                    break;
                case 7:
                    checkInToolOption(in);
                    break;
                case 8:
                    System.out.println("Exiting Warehouse application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose again.");
            }

            System.out.println(); // blank line after each operation
        } while (choice != 8);

        in.close();
    }

    /**
     * Prints the main menu options to the console.
     */

    private static void printMenu() {
        System.out.println("==== Warehouse Tool Manager ====");
        System.out.println("1. Add a new tool");
        System.out.println("2. List all tools");
        System.out.println("3. List available tools");
        System.out.println("4. List checked-out tools");
        System.out.println("5. Find Tool by Asset");
        System.out.println("6. Check OUT a tool");
        System.out.println("7. Check IN a tool");
        System.out.println("8. Quit");
        System.out.print("Enter your choice: ");
    }

    // --- Menu helper methods ---
    /**
     * Reads tool information from the user and adds a new item to the warehouse.
     *
     * <p>
     * The user can type {@code Q} at key prompts to cancel the tool entry process.
     * </p>
     *
     * @param in scanner used for console input
     */

    private static void addToolOption(Scanner in) {
        try {
            System.out.printf("%nEnter your tool%n");
            System.out.print("Enter asset ID (num only)(Type -1 to Quit): ");
            int asset = in.nextInt();
            in.nextLine(); // clear newline
            // Quit option
            if (asset == -1) {
                System.out.println("Tool entry cancelled. Returning to main menu.");
                return;
            }

            System.out.print("Enter tool name(Type \"Q\" to Quit): ");
            String name = in.nextLine();
            // Quit option
            if (name.equalsIgnoreCase("Q")) {
                System.out.println("Tool entry cancelled. Returning to main menu.");
                return;
            }

            System.out.print("Enter brand(Type \"Q\" to Quit): ");
            String brand = in.nextLine();
            // Quit option
            if (brand.equalsIgnoreCase("Q")) {
                System.out.println("Tool entry cancelled. Returning to main menu.");
                return;
            }

            System.out.print("Enter model(Type \"Q\" to Quit): ");
            String model = in.nextLine();
            // Quit option
            if (model.equalsIgnoreCase("Q")) {
                System.out.println("Tool entry cancelled. Returning to main menu.");
                return;
            }

            System.out.print("Enter serial number (num only)(Type -1 to Quit): ");
            int serial = in.nextInt();
            in.nextLine();
            if (serial == -1) {
                System.out.println("Tool entry cancelled. Returning to main menu.");
                return;
            }

            System.out.print("Enter description(Type \"Q\" to Quit): ");
            String desc = in.nextLine();
            // Quit option
            if (desc.equalsIgnoreCase("Q")) {
                System.out.println("Tool entry cancelled. Returning to main menu.");
                return;
            }

            System.out.print("Enter value (num only)(Type -1 to Quit): $");
            double value = in.nextDouble();
            in.nextLine();
            if (value == -1) {
                System.out.println("Tool entry cancelled. Returning to main menu.");
                return;
            }

            System.out.print("Enter location(Type \"Q\" to Quit): ");
            String loc = in.nextLine();
            // Quit option
            if (loc.equalsIgnoreCase("Q")) {
                System.out.println("Tool entry cancelled. Returning to main menu.");
                return;
            }

            System.out.print("Enter category(Type \"Q\" to Quit): ");
            String category = in.nextLine();
            // Quit option
            if (category.equalsIgnoreCase("Q")) {
                System.out.println("Tool entry cancelled. Returning to main menu.");
                return;
            }

            System.out.print("Enter subcategory (or leave blank if none)(Type \"Q\" to Quit): ");
            String subCat = in.nextLine();
            // Quit option
            if (subCat.equalsIgnoreCase("Q")) {
                System.out.println("Tool entry cancelled. Returning to main menu.");
                return;
            }
            if (subCat.trim().isEmpty()) {
                subCat = null;
            }

            System.out.print("Enter department(Type \"Q\" to Quit): ");
            String dept = in.nextLine();
            // Quit option
            if (dept.equalsIgnoreCase("Q")) {
                System.out.println("Tool entry cancelled. Returning to main menu.");
                return;
            }

            Tool t = new Tool(asset, name, brand, model, serial, desc, value,
                    loc, category, subCat, dept);
            warehouse.addTool(t);
            System.out.println("Tool added successfully.");
        } catch (Exception e) {
            System.out.println("Error adding tool. Please check your input.");
            in.nextLine(); // clear any leftover input
        }
    }

    /**
     * Prompts the user for an asset ID and displays the matching tool (if found).
     *
     * @param in scanner used for console input
     */

    private static void findToolByAssetOption(Scanner in) {
        System.out.printf("%nEnter asset ID: ");
        int assetId = in.nextInt();
        in.nextLine();

        try {
            warehouse.findToolByAssetPrint(assetId);
        } catch (ToolException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Prompts for an asset ID and checks out the tool if it is available.
     *
     * @param in scanner used for console input
     */

    private static void checkOutToolOption(Scanner in) {
        System.out.printf("%nEnter asset ID to check OUT: ");
        int assetId = in.nextInt();
        in.nextLine();

        try {
            warehouse.checkOutTool(assetId);
        } catch (ToolException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Prompts for an asset ID and checks in the tool if it is currently checked out.
     *
     * @param in scanner used for console input
     */

    private static void checkInToolOption(Scanner in) {
        System.out.printf("%nEnter asset ID to check IN: ");
        int assetId = in.nextInt();
        in.nextLine();

        try {
            warehouse.checkInTool(assetId);
        } catch (ToolException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}