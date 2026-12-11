package fleetmanagement;

/**
 * Interface: Rentable
 * Purpose: Establishes a common contract for all rentable vehicles to demonstrate
 * Polymorphism. Different vehicle types implement these methods uniquely while
 * sharing an identical method signature.
 */
public interface Rentable {
    double calculateRentalCost(int days);
    String performInspection();
}