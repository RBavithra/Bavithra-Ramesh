package model;

import observer.ACSystem;
import observer.LightSystem;

import java.util.ArrayList;
import java.util.List;

public class MeetingRoom {
    private int id;
    private int capacity;
    private int occupants;
    private boolean isBooked;
    private List<RoomObserver> observers;

    public MeetingRoom(int id) {
        this.id = id;
        this.capacity = 5; // default
        this.occupants = 0;
        this.isBooked = false;
        this.observers = new ArrayList<>();
        addObserver(new ACSystem());
        addObserver(new LightSystem());
    }

    public int getId() { return id; }
    public int getOccupants() { return occupants; }
    public boolean isBooked() { return isBooked; }
    public void setBooked(boolean booked) { isBooked = booked; }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
        System.out.println("Room " + id + " maximum capacity set to " + capacity + ".");
    }

    public void addOccupants(int num) {
        this.occupants = num;
        if (num >= 2) {
            notifyObservers(true);
            System.out.println("Room " + id + " is now occupied by " + num + " persons. AC and lights turned on.");
        } else {
            notifyObservers(false);
            System.out.println("Room " + id + " is now unoccupied. AC and lights turned off.");
        }
    }

    public void addObserver(RoomObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(boolean occupied) {
        for (RoomObserver observer : observers) {
            observer.update(occupied, this);
        }
    }
}
