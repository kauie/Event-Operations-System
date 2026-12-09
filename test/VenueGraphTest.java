package graph;

import java.util.List;

public class VenueGraphTest {
    public static void main(String[] args) {
        VenueGraph venue = new VenueGraph();
        venue.addZone("Gate");
        venue.addZone("Lobby");
        venue.addZone("Cafe");
        venue.addZone("Hall");
        venue.addZone("Storage");

        venue.connectZones("Gate", "Lobby");
        venue.connectZones("Gate", "Cafe");
        venue.connectZones("Lobby", "Hall");

        // BFS visits nearby zones first. DFS finishes one branch first.
        check(venue.breadthFirstOrder("Gate").equals(List.of("Gate", "Lobby", "Cafe", "Hall")),
                "BFS visit order");
        check(venue.depthFirstOrder("Gate").equals(List.of("Gate", "Lobby", "Hall", "Cafe")),
                "DFS visit order");

        // A route from a zone to itself should contain just that zone.
        check(venue.breadthFirstRoute("Gate", "Gate").equals(List.of("Gate")),
                "Start and destination are the same");

        // Storage exists but has no walkways. Unknown was never added.
        check(venue.breadthFirstRoute("Gate", "Storage").isEmpty(),
                "Disconnected destination");
        check(venue.breadthFirstRoute("Gate", "Unknown").isEmpty(),
                "Unknown destination");

        System.out.println("All 5 venue graph checks passed.");
    }

    private static void check(boolean passed, String testName) {
        if (passed == false) {
            System.out.println("FAIL: " + testName);
            System.exit(1);
        }

        System.out.println("PASS: " + testName);
    }
}