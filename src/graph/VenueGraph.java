package graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class VenueGraph {
    private final HashMap<String, ArrayList<String>> neighbors = new HashMap<>();

    public void addZone(String zoneName) {
        if (neighbors.containsKey(zoneName) == false) {
            neighbors.put(zoneName, new ArrayList<>());
        }
    }

    public boolean connectZones(String firstZone, String secondZone) {
        ArrayList<String> firstNeighbors = neighbors.get(firstZone);
        ArrayList<String> secondNeighbors = neighbors.get(secondZone);

        if (firstNeighbors == null || secondNeighbors == null) {
            return false;
        }

        if (firstZone.equals(secondZone) || firstNeighbors.contains(secondZone)) {
            return false;
        }

        // Add the walkway in both directions.
        firstNeighbors.add(secondZone);
        secondNeighbors.add(firstZone);
        return true;
    }

    public boolean areConnected(String firstZone, String secondZone) {
        ArrayList<String> firstNeighbors = neighbors.get(firstZone);

        if (firstNeighbors == null) {
            return false;
        }

        return firstNeighbors.contains(secondZone);
    }

    public ArrayList<String> breadthFirstOrder(String startZone) {
        HashMap<String, String> previousZone = new HashMap<>();
        return traverseBreadthFirst(startZone, previousZone);
    }

    private ArrayList<String> traverseBreadthFirst(
            String startZone, HashMap<String, String> previousZone) {
        ArrayList<String> visitOrder = new ArrayList<>();

        if (neighbors.containsKey(startZone) == false) {
            return visitOrder;
        }

        visitOrder.add(startZone);
        // The starting zone has no previous zone.
        previousZone.put(startZone, null);

        // Read zones from the front and add newly discovered zones at the end.
        for (int nextIndex = 0; nextIndex < visitOrder.size(); nextIndex++) {
            String currentZone = visitOrder.get(nextIndex);

            for (String nextZone : neighbors.get(currentZone)) {
                if (previousZone.containsKey(nextZone) == false) {
                    visitOrder.add(nextZone);

                    // Remember which zone led us here.
                    previousZone.put(nextZone, currentZone);
                }
            }
        }

        return visitOrder;
    }

    public ArrayList<String> breadthFirstRoute(String startZone, String destinationZone) {
        HashMap<String, String> previousZone = new HashMap<>();
        traverseBreadthFirst(startZone, previousZone);

        ArrayList<String> route = new ArrayList<>();

        if (previousZone.containsKey(destinationZone) == false) {
            return route;
        }

        ArrayList<String> backwardRoute = new ArrayList<>();
        String currentZone = destinationZone;

        // Follow the route backward from the destination to the start.
        while (currentZone != null) {
            backwardRoute.add(currentZone);
            currentZone = previousZone.get(currentZone);
        }

        // Read the backward list in reverse to put the start first.
        for (int index = backwardRoute.size() - 1; index >= 0; index--) {
            route.add(backwardRoute.get(index));
        }

        return route;
    }

    public ArrayList<String> depthFirstOrder(String startZone) {
        ArrayList<String> visitOrder = new ArrayList<>();
        HashSet<String> visited = new HashSet<>();

        if (neighbors.containsKey(startZone)) {
            visitDepthFirst(startZone, visited, visitOrder);
        }

        return visitOrder;
    }

    private void visitDepthFirst(
            String currentZone, HashSet<String> visited, ArrayList<String> visitOrder) {
        visited.add(currentZone);
        visitOrder.add(currentZone);

        for (String nextZone : neighbors.get(currentZone)) {
            if (visited.contains(nextZone) == false) {
                // Explore this branch before trying the next neighbor.
                visitDepthFirst(nextZone, visited, visitOrder);
            }
        }
    }
}