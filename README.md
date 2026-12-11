# Vehicle Rental & Fleet Management System (OOP Assignment 2)

## Project Structure
- `src/fleetmanagement/Rentable.java` - Common interface for polymorphic rental and inspection methods
- `src/fleetmanagement/Vehicle.java` - Abstract base class with encapsulation, constructor, getters, and setters
- `src/fleetmanagement/Car.java` - Derived subclass representing cars
- `src/fleetmanagement/Motorcycle.java` - Derived subclass representing motorcycles
- `src/fleetmanagement/Customer.java` - Collaborative class for customer details and license validation
- `src/fleetmanagement/FleetManager.java` - Collaborative class managing the vehicle collection
- `src/fleetmanagement/RentalTransaction.java` - Collaborative class processing bookings and receipts
- `src/fleetmanagement/MainApp.java` - Main entry point demonstrating all OOP features

## How to Compile and Run (Terminal / VS Code)
```bash
javac -d bin src/fleetmanagement/*.java
java -cp bin fleetmanagement.MainApp
```
Select option `3` when prompted to run the automated booking demonstration.
