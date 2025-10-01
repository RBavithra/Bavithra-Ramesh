package state.TrafficLight.model;

public class RedLight implements LightState {
    @Override
    public void change(TrafficLight light) {
        System.out.println("Switching from RED to GREEN...");
        light.setState(new GreenLight());
    }

    @Override
    public void display() {
        System.out.println("RED LIGHT: Stop!");
    }
}
