package mediator.ChatRoom.app;

import mediator.ChatRoom.model.*;
import java.util.*;

public class MediatorDemo {
    public static void main(String[] args) {
        ChatMediator mediator = new ChatMediatorImpl();
        Scanner sc = new Scanner(System.in);

        Map<String, User> users = new HashMap<>();

        System.out.println("=== Dynamic Chat Room ===");
        System.out.println("Commands:");
        System.out.println("1. join <username>   -> Add a new user");
        System.out.println("2. send <username>   -> Send a message from a user");
        System.out.println("3. exit              -> Quit the program\n");

        while (true) {
            System.out.print("Enter command: ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting chat...");
                break;
            }

            String[] parts = input.split(" ", 2);
            if (parts.length < 2) {
                System.out.println("Invalid command! Try again.");
                continue;
            }

            String command = parts[0];
            String argument = parts[1];

            switch (command.toLowerCase()) {
                case "join":
                    if (users.containsKey(argument)) {
                        System.out.println("User already exists!");
                    } else {
                        User newUser = new ConcreteUser(mediator, argument);
                        mediator.addUser(newUser);
                        users.put(argument, newUser);
                        System.out.println(argument + " joined the chatroom.");
                    }
                    break;

                case "send":
                    User sender = users.get(argument);
                    if (sender == null) {
                        System.out.println("User not found! Add them with 'join <username>' first.");
                        break;
                    }
                    System.out.print("Enter message: ");
                    String msg = sc.nextLine();
                    sender.send(msg);
                    break;

                default:
                    System.out.println("Unknown command! Try again.");
            }
        }

        sc.close();
    }
}
