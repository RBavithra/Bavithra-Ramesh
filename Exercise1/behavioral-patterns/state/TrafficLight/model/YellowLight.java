package state.TrafficLight.model;

public class YellowLight implements LightState {
    @Override
    public void change(TrafficLight light) {
        System.out.println("Switching from YELLOW to RED...");
        light.setState(new RedLight());
    }

    @Override
    public void display() {
        System.out.println("YELLOW LIGHT: Slow down!");
    }
}
