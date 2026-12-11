package fleetmanagement;

import java.util.Scanner;

/**
 * Main Class: MainApp
 * Purpose: Entry point of the application. Instantiates Base/Derived classes and
 * Collaborative classes, demonstrates setters/getters, polymorphism, and loops.
 */
public class MainApp {
    public static void main(String[] args) {
        // 1. Initialize Collaborative FleetManager
        FleetManager manager = new FleetManager("Shah Alam Central Branch");

        // 2. Instantiate Derived Classes (Inheritance)
        Car car1 = new Car("C001", "Perodua", "Myvi", 110.00, 5, "Automatic");
        Car car2 = new Car("C002", "Toyota", "Innova", 220.00, 7, "Automatic");
        Motorcycle moto1 = new Motorcycle("M001", "Yamaha", "Y15ZR", 45.00, 150, true);
        Motorcycle moto2 = new Motorcycle("M002", "Kawasaki", "Ninja 250", 95.00, 250, true);

        // Demonstrate Setter usage to adjust daily rate before adding to fleet
        car1.setBaseDailyRate(115.00);

        manager.addVehicle(car1);
        manager.addVehicle(car2);
        manager.addVehicle(moto1);
        manager.addVehicle(moto2);

        // 3. Demonstrate Polymorphism across the fleet via a for-each loop
        System.out.println("=== PRE-RENTAL SAFETY INSPECTIONS (POLYMORPHISM) ===");
        for (Vehicle v : manager.getFleet()) {
            // Calls the overridden performInspection() method specific to Car or Motorcycle
            System.out.println(v.performInspection());
        }

        // 4. Instantiate Collaborative Customer objects
        Customer cust1 = new Customer("CUST-101", "Mohamad Aniq Danial", "D9876543", true);
        Customer cust2 = new Customer("CUST-102", "Aiman Hakim", "D1234567", false);

        // 5. Interactive Menu Loop (while loop + switch/if-else control structures)
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        int txCounter = 1;

        while (running) {
            System.out.println("\n--- FLEET RENTAL MENU ---");
            System.out.println("1. View Available Vehicles");
            System.out.println("2. Rent a Vehicle");
            System.out.println("3. Simulate Sample Bookings & Exit");
            System.out.print("Select option: ");

            int choice = scanner.hasNextInt() ? scanner.nextInt() : 3;
            scanner.nextLine(); // clear buffer

            if (choice == 1) {
                manager.displayAvailableVehicles();
            } else if (choice == 2) {
                manager.displayAvailableVehicles();
                System.out.print("Enter Vehicle ID to rent (e.g., C001): ");
                String vid = scanner.nextLine();
                Vehicle selected = manager.findVehicleById(vid);

                if (selected != null) {
                    System.out.print("Enter number of rental days: ");
                    int days = scanner.nextInt();
                    scanner.nextLine();

                    RentalTransaction tx = new RentalTransaction("TX-" + (txCounter++), cust1, selected, days);
                    if (tx.processBooking()) {
                        tx.printReceipt();
                    }
                } else {
                    System.out.println("[Error] Vehicle ID not found.");
                }
            } else {
                // Automated demonstration run so output is guaranteed for report screenshots
                System.out.println("\nRunning Automated Booking Demonstration...");
                RentalTransaction demoTx1 = new RentalTransaction("TX-1001", cust1, car2, 3);
                if (demoTx1.processBooking()) {
                    demoTx1.printReceipt();
                }

                RentalTransaction demoTx2 = new RentalTransaction("TX-1002", cust2, moto2, 2);
                if (demoTx2.processBooking()) {
                    demoTx2.printReceipt();
                }

                manager.displayAvailableVehicles();
                running = false;
            }
        }
        scanner.close();
    }
}