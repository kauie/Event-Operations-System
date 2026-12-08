package graph;

import java.util.ArrayList;
import java.util.HashMap;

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
}