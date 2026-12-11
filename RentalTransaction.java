package fleetmanagement;

/**
 * Collaborative Class 3: RentalTransaction
 * Purpose: Coordinates a Customer and a Vehicle to process a rental booking,
 * apply loyalty discounts, update availability, and print an itemized receipt.
 */
public class RentalTransaction {
    private String transactionId;
    private Customer customer;
    private Vehicle vehicle;
    private int rentalDays;
    private double finalAmount;

    public RentalTransaction(String transactionId, Customer customer, Vehicle vehicle, int rentalDays) {
        this.transactionId = transactionId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.rentalDays = rentalDays;
        this.finalAmount = 0.0;
    }

    /**
     * Processes the booking using polymorphism (vehicle.calculateRentalCost)
     * and control structures (if-else validation).
     */
    public boolean processBooking() {
        if (!customer.hasValidLicense()) {
            System.out.println("[Error] Booking failed: Invalid driving license for " + customer.getFullName());
            return false;
        }
        if (!vehicle.isAvailable()) {
            System.out.println("[Error] Booking failed: " + vehicle.getModel() + " is already rented.");
            return false;
        }
        if (rentalDays <= 0) {
            System.out.println("[Error] Booking failed: Rental duration must be at least 1 day.");
            return false;
        }

        // Polymorphic method call: executes Car or Motorcycle logic dynamically
        double rawCost = vehicle.calculateRentalCost(rentalDays);

        // Apply 10% loyalty discount if eligible
        if (customer.isLoyaltyMember()) {
            this.finalAmount = rawCost * 0.90;
        } else {
            this.finalAmount = rawCost;
        }

        vehicle.setAvailable(false); // Encapsulated state update
        return true;
    }

    public void printReceipt() {
        System.out.println("\n================ RENTAL RECEIPT ================");
        System.out.println("Transaction ID : " + transactionId);
        System.out.println("Customer       : " + customer.getFullName() + " (ID: " + customer.getCustomerId() + ")");
        System.out.println("Loyalty Member : " + (customer.isLoyaltyMember() ? "Yes (10% Discount Applied)" : "No"));
        System.out.println("Vehicle        : " + vehicle.getBrand() + " " + vehicle.getModel() + " [" + vehicle.getVehicleId() + "]");
        System.out.println("Duration       : " + rentalDays + " day(s)");
        System.out.printf("Total Payable  : RM %.2f%n", finalAmount);
        System.out.println("================================================\n");
    }
}