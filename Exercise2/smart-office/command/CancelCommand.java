package command;

import model.MeetingRoom;

public class CancelCommand implements Command {
    private MeetingRoom room;

    public CancelCommand(MeetingRoom room) {
        this.room = room;
    }

    @Override
    public void execute() {
        if (room.isBooked()) {
            room.setBooked(false);
            System.out.println("Booking for Room " + room.getId() + " cancelled successfully.");
        } else {
            System.out.println("Room " + room.getId() + " is not booked. Cannot cancel booking.");
        }
    }
}
