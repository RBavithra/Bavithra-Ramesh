package factory.VehicleFactoryApp.model;

public class Car implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Driving a car smoothly on the road.");
    }
}
