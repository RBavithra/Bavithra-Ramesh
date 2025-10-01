package observer;

import model.MeetingRoom;
import model.RoomObserver;

public class LightSystem implements RoomObserver {
    @Override
    public void update(boolean occupied, MeetingRoom room) {
        if (occupied) {
            System.out.println("Lights turned ON for Room " + room.getId());
        } else {
            System.out.println("Lights turned OFF for Room " + room.getId());
        }
    }
}
