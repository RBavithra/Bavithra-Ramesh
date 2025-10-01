package prototype.GameWorld.app;

import prototype.GameWorld.model.Character;
import prototype.GameWorld.service.CharacterCache;
import java.util.Scanner;

public class PrototypeGame {
    public static void main(String[] args) {
        // Load all prototype characters into cache
        CharacterCache.loadCache();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== GameWorld Character Cloning ===");
            System.out.println("Choose a character to clone:");
            System.out.println("1. Warrior");
            System.out.println("2. Archer");
            System.out.println("3. Enemy Minion");
            System.out.println("4. Boss");
            System.out.println("5. Exit");
            System.out.print("Enter choice (1-5): ");

            String choice = scanner.nextLine();
            if (choice.equals("5")) {
                System.out.println("Exiting...");
                break;
            }

            Character character = CharacterCache.getCharacter(choice);

            if (character != null) {
                System.out.println("Character cloned: " + character.getType());
                character.display();
            } else {
                System.out.println("Invalid choice!");
            }
        }

        scanner.close();
    }
}
