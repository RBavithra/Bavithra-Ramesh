package observer;

import model.MeetingRoom;
import model.RoomObserver;

public class ACSystem implements RoomObserver {
    @Override
    public void update(boolean occupied, MeetingRoom room) {
        if (occupied) {
            System.out.println("AC turned ON for Room " + room.getId());
        } else {
            System.out.println("AC turned OFF for Room " + room.getId());
        }
    }
}
