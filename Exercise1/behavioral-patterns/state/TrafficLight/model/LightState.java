package state.TrafficLight.model;

public interface LightState {
    void change(TrafficLight light);
    void display();
}
