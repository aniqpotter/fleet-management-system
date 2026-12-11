package fleetmanagement;

/**
 * Base Class: Vehicle
 * Purpose: Represents the foundational entity selected in Assignment 1.
 * Demonstrates Encapsulation (private fields with public getters/setters)
 * and serves as the superclass for specialized vehicle types.
 */
public abstract class Vehicle implements Rentable {
    // Private attributes enforce data privacy and security (Encapsulation)
    private String vehicleId;
    private String brand;
    private String model;
    private double baseDailyRate;
    private boolean isAvailable;

    /**
     * Parameterized Constructor
     * Purpose: Initializes all core attributes when a Vehicle object is instantiated.
     */
    public Vehicle(String vehicleId, String brand, String model, double baseDailyRate) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        setBaseDailyRate(baseDailyRate); // Uses setter to enforce validation
        this.isAvailable = true;
    }

    // --- Getter Methods (Attribute Retrieval) ---
    public String getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getBaseDailyRate() {
        return baseDailyRate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // --- Setter Methods (Controlled Attribute Modification) ---
    public void setVehicleId(String vehicleId) {
        if (vehicleId != null && !vehicleId.trim().isEmpty()) {
            this.vehicleId = vehicleId;
        }
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setBaseDailyRate(double baseDailyRate) {
        // Control structure (if-else) prevents negative pricing
        if (baseDailyRate > 0) {
            this.baseDailyRate = baseDailyRate;
        } else {
            System.out.println("[Warning] Invalid rate. Defaulting to RM 50.00/day.");
            this.baseDailyRate = 50.0;
        }
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    /**
     * Displays core vehicle details. Can be extended by subclasses.
     */
    public String getVehicleSummary() {
        return String.format("[%s] %s %s | Base Rate: RM%.2f/day | Status: %s",
                vehicleId, brand, model, baseDailyRate, (isAvailable ? "Available" : "Rented"));
    }
}