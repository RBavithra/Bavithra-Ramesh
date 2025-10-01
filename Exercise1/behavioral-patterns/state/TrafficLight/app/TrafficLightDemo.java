package state.TrafficLight.app;

import state.TrafficLight.model.*;
import java.util.Scanner;

public class TrafficLightDemo {
    public static void main(String[] args) {
        TrafficLight light = new TrafficLight();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Traffic Light Simulation ===");
        System.out.println("Type 'next' to switch light, 'exit' to quit.\n");

        while (true) {
            light.showLight();
            System.out.print("Command: ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Exiting traffic system...");
                break;
            } else if (input.equalsIgnoreCase("next")) {
                light.change();
            } else {
                System.out.println("Invalid command! Type 'next' or 'exit'.");
            }
        }

        sc.close();
    }
}
