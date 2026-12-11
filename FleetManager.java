package fleetmanagement;

import java.util.ArrayList;
import java.util.List;

/**
 * Collaborative Class 2: FleetManager
 * Purpose: Manages the collection of Vehicle objects, performs searches,
 * and executes fleet-wide inspections using loops and conditional logic.
 */
public class FleetManager {
    private String branchName;
    private List<Vehicle> fleet;

    public FleetManager(String branchName) {
        this.branchName = branchName;
        this.fleet = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle != null) {
            fleet.add(vehicle);
        }
    }

    public List<Vehicle> getFleet() {
        return fleet;
    }

    /**
     * Searches for a vehicle by ID using a for-each loop and if-statement.
     */
    public Vehicle findVehicleById(String id) {
        for (Vehicle v : fleet) {
            if (v.getVehicleId().equalsIgnoreCase(id)) {
                return v;
            }
        }
        return null;
    }

    /**
     * Displays all available vehicles in the branch.
     */
    public void displayAvailableVehicles() {
        System.out.println("\n--- Available Fleet at " + branchName + " ---");
        int count = 0;
        for (Vehicle v : fleet) {
            if (v.isAvailable()) {
                System.out.println((++count) + ". " + v.getVehicleSummary());
            }
        }
        if (count == 0) {
            System.out.println("No vehicles currently available.");
        }
    }
}