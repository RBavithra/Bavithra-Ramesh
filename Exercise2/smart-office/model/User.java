package model;

public class User {
    private String name;
    private String email; // Optional for notifications

    public User(String name) {
        this.name = name;
    }

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // Optional: notify user when booking is released
    public void notifyBookingReleased(MeetingRoom room) {
        System.out.println("Notification: " + name + ", your booking for Room " + room.getId() + " has been released.");
        // In real app, send email/SMS using email field
    }
}
