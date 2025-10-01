package state.TrafficLight.model;

public class TrafficLight {
    private LightState state;

    public TrafficLight() {
        state = new RedLight(); // Start at RED
    }

    public void setState(LightState state) {
        this.state = state;
    }

    public void change() {
        state.change(this);
    }

    public void showLight() {
        state.display();
    }
}
