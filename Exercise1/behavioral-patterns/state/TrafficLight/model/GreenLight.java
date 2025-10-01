package state.TrafficLight.model;

public class GreenLight implements LightState {
    @Override
    public void change(TrafficLight light) {
        System.out.println("Switching from GREEN to YELLOW...");
        light.setState(new YellowLight());
    }

    @Override
    public void display() {
        System.out.println("GREEN LIGHT: Go!");
    }
}
