package app;

import graph.VenueGraph;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Create a small venue map for the demo.
        VenueGraph venue = new VenueGraph();
        venue.addZone("Gate");
        venue.addZone("Lobby");
        venue.addZone("Hall");
        venue.connectZones("Gate", "Lobby");
        venue.connectZones("Lobby", "Hall");

        Scanner input = new Scanner(System.in);
        boolean running = true;

        // Keep showing the menu until the user chooses Exit.
        while (running == true) {
            System.out.println();
            System.out.println("1. Show BFS visit order");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            if (input.hasNextLine() == false) {
                break;
            }

            String choice = input.nextLine().trim();

            // Run the feature that matches the user's menu choice.
            if (choice.equals("1")) {
                System.out.println(venue.breadthFirstOrder("Gate"));
            } else if (choice.equals("0")) {
                running = false;
            } else {
                System.out.println("Please enter 1 or 0.");
            }
        }

        input.close();
    }
}