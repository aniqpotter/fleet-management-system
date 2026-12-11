package fleetmanagement;

/**
 * Derived Class: Motorcycle
 * Purpose: Inherits from Vehicle and introduces motorcycle-specific attributes
 * (engineCC, helmetIncluded) and distinct polymorphic rental logic.
 */
public class Motorcycle extends Vehicle {
    private int engineCC;
    private boolean helmetIncluded;

    public Motorcycle(String vehicleId, String brand, String model, double baseDailyRate,
                      int engineCC, boolean helmetIncluded) {
        super(vehicleId, brand, model, baseDailyRate);
        this.engineCC = engineCC;
        this.helmetIncluded = helmetIncluded;
    }

    public int getEngineCC() {
        return engineCC;
    }

    public void setEngineCC(int engineCC) {
        if (engineCC >= 50) {
            this.engineCC = engineCC;
        }
    }

    public boolean isHelmetIncluded() {
        return helmetIncluded;
    }

    public void setHelmetIncluded(boolean helmetIncluded) {
        this.helmetIncluded = helmetIncluded;
    }

    /**
     * Polymorphic Implementation 2:
     * Motorcycles add a RM15/day high-CC fee if engine >= 250cc and RM5 flat helmet gear fee.
     */
    @Override
    public double calculateRentalCost(int days) {
        double total = getBaseDailyRate() * days;
        if (engineCC >= 250) {
            total += (15.00 * days); // Superbike/touring tier surcharge
        }
        if (helmetIncluded) {
            total += 5.00;
        }
        return total;
    }

    @Override
    public String performInspection() {
        return "Motorcycle Inspection (" + getVehicleId() + "): Checked chain tension, brake pads, and "
                + engineCC + "cc engine.";
    }

    @Override
    public String getVehicleSummary() {
        return super.getVehicleSummary() + String.format(" | Engine: %dcc | Helmet: %s",
                engineCC, (helmetIncluded ? "Yes" : "No"));
    }
}