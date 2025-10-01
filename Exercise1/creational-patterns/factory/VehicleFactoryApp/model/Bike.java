package factory.VehicleFactoryApp.model;

public class Bike implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Riding a bike swiftly through traffic.");
    }
}
