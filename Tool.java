/**
 * <h2>Tool Class</h2>
 *
 * <p><b>Problem Statement:</b><br>
 * This class represents a single tool or piece of equipment in a warehouse
 * inventory system. Each tool has identifying information such as asset ID,
 * brand, model, serial number, and description. Tools may also include an 
 * optional subcategory. The class is responsible for storing tool details
 * and tracking whether the tool is currently checked out or available.
 * </p>
 *
 *
 * <p><b>Instance Variables:</b></p>
 * <ul>
 *   <li><b>asset</b> — Unique numeric ID for this tool.</li>
 *   <li><b>name</b> — Name of the tool.</li>
 *   <li><b>brand</b> — Manufacturer or brand.</li>
 *   <li><b>model</b> — Model name/number.</li>
 *   <li><b>serialNumber</b> — Serial number for the tool.</li>
 *   <li><b>description</b> — Short identifying description.</li>
 *   <li><b>value</b> — Replacement monetary value.</li>
 *   <li><b>checkedOut</b> — True if the tool is checked out.</li>
 *   <li><b>location</b> — Current storage location.</li>
 *   <li><b>category</b> — General category (e.g., Power Tools).</li>
 *   <li><b>subCategory</b> — Optional more specific classification.</li>
 *   <li><b>department</b> — Department responsible for tool.</li>
 * </ul>
 *
 * @author Ryan Reeder
 * @version Lab - 16 Final Programming Project
 */

public class Tool {
    // instance variables - replace the example below with your own
    private int asset;          // Unique ID (e.g., "10023")
    private String name;           // Tool name (e.g., "Impact Wrench")
    private String brand;          // e.g., "Milwaukee"
    private String model;          // e.g., "M18 Fuel"
    private int serialNumber;      // Tool serial #
    private String description;    // Short description
    private double value;          // replacement cost

    private boolean checkedOut;    // True if currently checked out
    private String location;       // Shelf, room, truck, etc.
    private String category;       // e.g. "Power Tools"
    private String subCategory;    // OPTIONAL, may be null/blank
    private String department;     // e.g. "Maintenance", "Mechanical"

    /**
     * Constructs a Tool with all inventory fields.
     *
     * <p>
     * The subcategory is optional. If {@code subCategory} is {@code null} or blank,
     * the field is stored as {@code null} and displayed as "None" in {@link #toString()}.
     * </p>
     *
     * @param asset unique asset ID
     * @param name tool name
     * @param brand manufacturer/brand
     * @param model model name/number
     * @param serialNumber serial number
     * @param description brief description
     * @param value replacement value
     * @param location current storage location
     * @param category high-level category
     * @param subCategory optional subcategory (may be {@code null} or blank)
     * @param department department responsible for the tool
     */
    public Tool(int asset, String name, String brand, String model, int serialNumber, String description, double value, 
    String location, String category, String subCategory, String department) {
        this.asset = asset;
        this.name = name;
        this.brand = brand;
        this.model = model;
        this.serialNumber = serialNumber;
        this.description = description;
        this.value = value;

        checkedOut = false;

        this.location = location;
        this.category = category;

        // Handle optional subcategory
        if (subCategory == null || subCategory.trim().isEmpty()) {
            this.subCategory = null; 
        } else {
            this.subCategory = subCategory.trim();
        }

        this.department = department;
    }
    // Getters

    /** @return the unique asset ID for this tool. */
    public int getAsset() { return asset; }

    /** @return the tool name. */
    public String getName() { return name; }

    /** @return the tool manufacturer/brand. */
    public String getBrand() { return brand; }

    /** @return the tool model name/number. */
    public String getModel() { return model; }

    /** @return the tool serial number. */
    public int getSerialNumber() { return serialNumber; }

    /** @return a short description of the tool. */
    public String getDescription() { return description; }

    /** @return the replacement value of the tool. */
    public double getValue() { return value; }

    /** @return {@code true} if the tool is currently checked out. */
    public boolean isCheckedOut() { return checkedOut; }

    /** @return the current storage location for the tool. */
    public String getLocation() { return location; }

    /** @return the high-level category for the tool. */
    public String getCategory() { return category; }

    /**
     * Returns the optional subcategory.
     *
     * @return subcategory text, or {@code null} if none was provided
     */
    public String getSubCategory() { return subCategory; }

    /** @return the department responsible for the tool. */
    public String getDepartment() { return department; }

    // Check-Out / Check-In Logic

    /**
     * Marks this tool as checked out.
     * <p>
     * This method sets the {@code checkedOut} flag to {@code true}.
     * It is intended to be called only after the Warehouse has verified
     * that the tool is currently available.
     * </p>
     */
    public void toolCheckOut() {
        checkedOut = true;
    }

    /**
     * Marks this tool as checked in (available).
     * <p>
     * This method sets the {@code checkedOut} flag to {@code false}.
     * It is intended to be called only after the Warehouse has verified
     * that the tool is currently checked out.
     * </p>
     */
    public void toolCheckIn() {
        checkedOut = false;
    }

    /**
     * Returns a formatted multi-line description of this tool.
     *
     * @return formatted tool information suitable for printing
     */
    @Override
    public String toString() {
        // If subcategory is blank, we don't show it.
        String subCat = (subCategory == null || subCategory.isEmpty())
            ? "None"
            : subCategory;

        String toolAvailability = checkedOut
            ? "Tool is Checked Out"
            : "Tool is Available";

        return String.format(
            "Tool Name: %s%n" +
            "Asset: %d%n" +
            "Model: %s%n" +
            "Serial Number: %d%n" +
            "Brand: %s%n" +
            "Value: $%.2f%n" +
            "Category: %s%n" +
            "Subcategory: %s%n" +
            "Dept: %s%n" +
            "Location: %s%n" +
            "Status: %s%n",
            name, asset, model,
            serialNumber, brand, value,
            category, subCat,
            department, location,
            toolAvailability
        );
    }
}