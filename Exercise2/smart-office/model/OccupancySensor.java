package model;

public class OccupancySensor {
    private MeetingRoom room;

    public OccupancySensor(MeetingRoom room) {
        this.room = room;
    }

    // Simulate detecting occupants entering/leaving the room
    public void detectOccupants(int num) {
        room.addOccupants(num);
    }

    // Optional: check if room is empty and auto-release booking
    public void autoReleaseBooking() {
        if (room.getOccupants() < 2 && room.isBooked()) {
            room.setBooked(false);
            System.out.println("Room " + room.getId() + " booking automatically released due to no occupancy.");
        }
    }
}

