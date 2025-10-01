package model;

public interface RoomObserver {
    void update(boolean occupied, MeetingRoom room);
}
