package app;

import model.Office;
import model.MeetingRoom;
import command.BookingCommand;
import command.CancelCommand;

import java.util.Scanner;

public class SmartOfficeApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Office office = Office.getInstance();

        System.out.println("Enter number of rooms to configure:");
        int roomCount = sc.nextInt();
        office.configureRooms(roomCount);

        while (true) {
            System.out.println("\nEnter command (config, capacity, add, block, cancel, exit):");
            String cmd = sc.next();

            if (cmd.equalsIgnoreCase("exit")) break;

            switch (cmd.toLowerCase()) {
                case "capacity":
                    int roomId = sc.nextInt();
                    int cap = sc.nextInt();
                    MeetingRoom room = office.getRoomById(roomId);
                    if (room != null) room.setCapacity(cap);
                    break;

                case "add":
                    int addRoomId = sc.nextInt();
                    int occupants = sc.nextInt();
                    MeetingRoom addRoom = office.getRoomById(addRoomId);
                    if (addRoom != null) addRoom.addOccupants(occupants);
                    break;

                case "block":
                    int bRoomId = sc.nextInt();
                    String time = sc.next();
                    int duration = sc.nextInt();
                    MeetingRoom bRoom = office.getRoomById(bRoomId);
                    if (bRoom != null) {
                        BookingCommand book = new BookingCommand(bRoom, time, duration);
                        book.execute();
                    }
                    break;

                case "cancel":
                    int cRoomId = sc.nextInt();
                    MeetingRoom cRoom = office.getRoomById(cRoomId);
                    if (cRoom != null) {
                        CancelCommand cancel = new CancelCommand(cRoom);
                        cancel.execute();
                    }
                    break;

                default:
                    System.out.println("Invalid command.");
            }
        }
        sc.close();
        System.out.println("Exiting Smart Office App.");
    }
}
