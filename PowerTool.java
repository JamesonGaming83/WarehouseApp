/**
 * <h2>PowerTool</h2>
 *
 * <p>
 * Represents a {@link Tool} that requires electrical power. In addition to the
 * standard Tool fields (asset ID, name, brand, model, etc.), a PowerTool tracks:
 * </p>
 * <ul>
 *   <li><b>voltage</b> — the nominal operating voltage (e.g., 18V, 120V)</li>
 *   <li><b>isCordless</b> — whether the tool is battery-powered ({@code true}) or corded</li>
 * </ul>
 *
 * <p>
 * This class is mainly used for inventory organization and reporting; check-in/check-out
 * behavior is inherited from {@link Tool}.
 * </p>
 *
 * @author Ryan Reeder
 * @version Lab - 16 Final Programming Project
 */
public class PowerTool extends Tool {
    /** Nominal operating voltage (e.g., 18, 20, 120). */
    private int voltage;

    /** True if the tool is battery-powered; false if corded. */
    private boolean isCordless;
    /**
     * Constructs a PowerTool with all inventory fields.
     *
     * @param asset asset ID used to uniquely identify the tool
     * @param name tool name
     * @param brand manufacturer/brand
     * @param model model name/number
     * @param serialNumber serial number
     * @param description brief description
     * @param value replacement value
     * @param location current storage location
     * @param category high-level category
     * @param subCategory optional subcategory (may be {@code null} or blank)
     * @param department owning/using department
     * @param voltage operating voltage
     * @param isCordless whether the tool is cordless
     */
    public PowerTool(int asset, String name, String brand, String model,
    int serialNumber, String description, double value,
    String location, String category, String subCategory,
    String department,
    int voltage, boolean isCordless) {
        // Call the Tool constructor
        super(asset, name, brand, model, serialNumber, description, value,
            location, category, subCategory, department);

        this.voltage = voltage;
        this.isCordless = isCordless;
    }

    /**
     * @return the nominal operating voltage
     */
    public int getVoltage() {
        return voltage;
    }

    /**
     * @return {@code true} if the tool is cordless (battery-powered)
     */
    public boolean isCordless() {
        return isCordless;
    }

    @Override
    public String toString() {
        // Start with Tool's formatted string
        String base = super.toString();
        return base + String.format("%nVoltage: %dV%nCordless: %b", voltage, isCordless);
    }
}