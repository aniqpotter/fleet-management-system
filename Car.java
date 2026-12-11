package fleetmanagement;

/**
 * Derived Class: Car
 * Purpose: Inherits from Vehicle and introduces car-specific attributes
 * (seatingCapacity, transmissionType) and polymorphic rental pricing.
 */
public class Car extends Vehicle {
    private int seatingCapacity;
    private String transmissionType;

    public Car(String vehicleId, String brand, String model, double baseDailyRate,
               int seatingCapacity, String transmissionType) {
        super(vehicleId, brand, model, baseDailyRate); // Calls Base Class constructor
        this.seatingCapacity = seatingCapacity;
        this.transmissionType = transmissionType;
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    public void setSeatingCapacity(int seatingCapacity) {
        if (seatingCapacity >= 2 && seatingCapacity <= 12) {
            this.seatingCapacity = seatingCapacity;
        }
    }

    public String getTransmissionType() {
        return transmissionType;
    }

    public void setTransmissionType(String transmissionType) {
        this.transmissionType = transmissionType;
    }

    /**
     * Polymorphic Implementation 1:
     * Cars include a flat RM20.00 insurance fee plus a 10% surcharge if seating > 5 (MPV/SUV).
     */
    @Override
    public double calculateRentalCost(int days) {
        double total = getBaseDailyRate() * days;
        if (seatingCapacity > 5) {
            total *= 1.10; // 10% large-vehicle surcharge
        }
        return total + 20.00; // Standard car insurance fee
    }

    @Override
    public String performInspection() {
        return "Car Inspection (" + getVehicleId() + "): Checked engine oil, tire pressure, airbags, and "
                + transmissionType + " gearbox.";
    }

    @Override
    public String getVehicleSummary() {
        return super.getVehicleSummary() + String.format(" | Seats: %d (%s)", seatingCapacity, transmissionType);
    }
}