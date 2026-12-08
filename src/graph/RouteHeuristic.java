package graph;

import java.util.ArrayList;
import java.util.HashMap;

public class RouteHeuristic {
    public static int entryCost(int crowdLevel) {
        // One point for walking, plus a penalty for entering a crowded zone.
        return 1 + crowdLevel;
    }

    public static int routeCost(
            ArrayList<String> route, HashMap<String, Integer> crowdLevels) {
        int totalCost = 0;

        // Start at index 1 because we are already in the first zone.
        for (int index = 1; index < route.size(); index++) {
            String zone = route.get(index);
            // If no crowd level was entered, treat the zone as quiet.
            int crowdLevel = crowdLevels.getOrDefault(zone, 0);
            totalCost = totalCost + entryCost(crowdLevel);
        }

        return totalCost;
    }
}