package factory.VehicleFactoryApp.app;

import factory.VehicleFactoryApp.model.Vehicle;
import factory.VehicleFactoryApp.factory.VehicleFactory;
import java.util.Scanner;

public class FactoryDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Vehicle Factory Demo ===");
            System.out.println("Choose vehicle type to create:");
            System.out.println("1. Car");
            System.out.println("2. Bike");
            System.out.println("3. Exit");
            System.out.print("Enter choice (1/2/3): ");

            String choice = scanner.nextLine();
            if (choice.equals("3")) {
                System.out.println("Exiting...");
                break;
            }

            Vehicle vehicle = null;
            switch (choice) {
                case "1": vehicle = VehicleFactory.createVehicle("car"); break;
                case "2": vehicle = VehicleFactory.createVehicle("bike"); break;
                default:
                    System.out.println("Invalid choice!");
                    continue;
            }

            System.out.println("Vehicle created: " + vehicle.getClass().getSimpleName());
            vehicle.drive();
        }
        scanner.close();
    }
}
