package factory.VehicleFactoryApp.factory;

import factory.VehicleFactoryApp.model.Vehicle;
import factory.VehicleFactoryApp.model.Car;
import factory.VehicleFactoryApp.model.Bike;

public class VehicleFactory {
    public static Vehicle createVehicle(String type) {
        if (type.equalsIgnoreCase("car")) {
            return new Car();
        } else if (type.equalsIgnoreCase("bike")) {
            return new Bike();
        } else {
            return null;
        }
    }
}
