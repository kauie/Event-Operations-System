package app;

import graph.RouteHeuristic;
import graph.VenueGraph;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Build two routes from Gate to Hall for the demo.
        VenueGraph venue = new VenueGraph();
        venue.addZone("Gate");
        venue.addZone("Lobby");
        venue.addZone("Cafe");
        venue.addZone("Patio");
        venue.addZone("Hall");

        venue.connectZones("Gate", "Lobby");
        venue.connectZones("Lobby", "Hall");
        venue.connectZones("Gate", "Cafe");
        venue.connectZones("Cafe", "Patio");
        venue.connectZones("Patio", "Hall");

        Scanner input = new Scanner(System.in);
        boolean running = true;

        // Keep showing the menu until the user exits.
        while (running == true) {
            System.out.println();
            System.out.println("1. Show BFS visit order");
            System.out.println("2. Show DFS visit order");
            System.out.println("3. Suggest a crowd-aware route");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            if (input.hasNextLine() == false) {
                break;
            }

            String choice = input.nextLine().trim();

            if (choice.equals("1")) {
                System.out.println(venue.breadthFirstOrder("Gate"));
            } else if (choice.equals("2")) {
                System.out.println(venue.depthFirstOrder("Gate"));
            } else if (choice.equals("3")) {
                showCrowdAwareRoute(venue);
            } else if (choice.equals("0")) {
                running = false;
            } else {
                System.out.println("Please enter 0, 1, 2, or 3.");
            }
        }

        input.close();
    }

    private static void showCrowdAwareRoute(VenueGraph venue) {
        HashMap<String, Integer> crowdLevels = new HashMap<>();

        // Set a sample crowd level so the demo can show why the route changes.
        crowdLevels.put("Lobby", 3);

        ArrayList<String> shortestRoute = venue.breadthFirstRoute("Gate", "Hall");
        ArrayList<String> quietRoute = venue.crowdAwareRoute("Gate", "Hall", crowdLevels);

        System.out.println("Shortest by walkways: " + shortestRoute);
        System.out.println("Crowd-aware route: " + quietRoute);
        System.out.println("Crowd-aware score: " + RouteHeuristic.routeCost(quietRoute, crowdLevels));
    }
}