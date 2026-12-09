package graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class RouteHeuristicTest {
    public static void main(String[] args) {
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

        HashMap<String, Integer> crowdLevels = new HashMap<>();

        // With no crowd penalty, the route with fewer walkways wins.
        ArrayList<String> route = venue.crowdAwareRoute("Gate", "Hall", crowdLevels);
        check(route.equals(List.of("Gate", "Lobby", "Hall")),
                "Shorter route wins when Lobby is quiet");

        // Entering a crowded Lobby costs 4 points. Entering Hall costs 1.
        crowdLevels.put("Lobby", 3);
        check(RouteHeuristic.routeCost(route, crowdLevels) == 5,
                "Crowded Lobby adds a penalty to the route score");

        // The extra walkway is worth it when the route avoids Lobby.
        route = venue.crowdAwareRoute("Gate", "Hall", crowdLevels);
        check(route.equals(List.of("Gate", "Cafe", "Patio", "Hall")),
                "Quieter route wins when Lobby is crowded");

        System.out.println("All 3 route heuristic checks passed.");
    }

    private static void check(boolean passed, String testName) {
        if (passed == false) {
            System.out.println("FAIL: " + testName);
            System.exit(1);
        }

        System.out.println("PASS: " + testName);
    }
}