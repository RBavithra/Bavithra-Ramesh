package mediaplayer.app;

import mediaplayer.model.MediaAdapter;
import java.util.Scanner;

public class AdapterPatternDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Media Player ---");
            System.out.println("1. Play MP3");
            System.out.println("2. Play MP4");
            System.out.println("3. Play VLC");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            MediaPlayer player;

            switch (choice) {
                case 1:
                    System.out.print("Enter MP3 file name: ");
                    String mp3 = sc.nextLine();
                    System.out.println("Playing mp3 file: " + mp3);
                    break;

                case 2:
                    System.out.print("Enter MP4 file name: ");
                    String mp4 = sc.nextLine();
                    player = new MediaAdapter("mp4");
                    player.play("mp4", mp4);
                    break;

                case 3:
                    System.out.print("Enter VLC file name: ");
                    String vlc = sc.nextLine();
                    player = new MediaAdapter("vlc");
                    player.play("vlc", vlc);
                    break;

                case 4:
                    System.out.println("Exiting Media Player. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }
}
