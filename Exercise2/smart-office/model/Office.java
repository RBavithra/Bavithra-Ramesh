package model;

import java.util.*;

public class Office {
    private static Office instance;
    private List<MeetingRoom> rooms;

    private Office() {
        rooms = new ArrayList<>();
    }

    public static Office getInstance() {
        if (instance == null) {
            instance = new Office();
        }
        return instance;
    }

    public void configureRooms(int count) {
        rooms.clear();
        for (int i = 1; i <= count; i++) {
            rooms.add(new MeetingRoom(i));
        }
        System.out.println("Office configured with " + count + " meeting rooms.");
    }

    public List<MeetingRoom> getRooms() {
        return rooms;
    }

    public MeetingRoom getRoomById(int id) {
        for (MeetingRoom room : rooms) {
            if (room.getId() == id) return room;
        }
        return null;
    }
}
