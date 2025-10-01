package command;

import model.MeetingRoom;

public class BookingCommand implements Command {
    private MeetingRoom room;
    private String time;
    private int duration;

    public BookingCommand(MeetingRoom room, String time, int duration) {
        this.room = room;
        this.time = time;
        this.duration = duration;
    }

    @Override
    public void execute() {
        if (!room.isBooked()) {
            room.setBooked(true);
            System.out.println("Room " + room.getId() + " booked from " + time + " for " + duration + " minutes.");
        } else {
            System.out.println("Room " + room.getId() + " is already booked during this time. Cannot book.");
        }
    }
}
