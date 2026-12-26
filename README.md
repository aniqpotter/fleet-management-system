# Vehicle Rental & Fleet Management System (OOP Assignments 2 & 3)

A Java application developed for the Object-Oriented Programming course (`CCS20704 / DCS20504 / CCS23803`) at Management & Science University (MSU). The project demonstrates core OOP principles—encapsulation, inheritance, abstraction, and runtime polymorphism—across both a **console interface (Assignment 2)** and an **event-driven Java Swing GUI (Assignment 3)**.

## Features
- **Polymorphic Architecture:** `Rentable` interface and `Vehicle` base class with overridden `calculateRentalCost(int days)` and `performInspection()` methods in `Car` and `Motorcycle`.
- **Console App (`MainApp.java`):** Menu-driven fleet viewer, rental booking, and automated booking demonstration.
- **Java Swing GUI (`FleetRentalGUI.java`):** Interactive booking form with vehicle dropdown (`JComboBox`), customer details, loyalty discount (`10%`) & license validation checkboxes (`JCheckBox`), safety inspection runner, formatted receipt area (`JTextArea`), and `JOptionPane` input validation.

## Project Structure
- `src/fleetmanagement/Rentable.java` — Common interface for polymorphic rental and inspection methods
- `src/fleetmanagement/Vehicle.java` — Abstract base class with encapsulation, constructor, getters, and setters
- `src/fleetmanagement/Car.java` — Derived subclass representing cars
- `src/fleetmanagement/Motorcycle.java` — Derived subclass representing motorcycles
- `src/fleetmanagement/Customer.java` — Collaborative class for customer details and license validation
- `src/fleetmanagement/FleetManager.java` — Collaborative class managing the vehicle collection
- `src/fleetmanagement/RentalTransaction.java` — Collaborative class processing bookings and receipts
- `src/fleetmanagement/MainApp.java` — Console entry point demonstrating all OOP features (Assignment 2)
- `src/fleetmanagement/FleetRentalGUI.java` — Java Swing GUI entry point with event handlers and polymorphism (Assignment 3)

## How to Compile and Run (Terminal / VS Code)

**Compile all files:**
```bash
javac -d bin src/fleetmanagement/*.java
