package graph;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class VenueGraphTest {
    @Test
    public void bfsAndDfsVisitZonesInDifferentOrders() {
        VenueGraph venue = new VenueGraph();
        venue.addZone("Gate");
        venue.addZone("Lobby");
        venue.addZone("Cafe");
        venue.addZone("Hall");
        venue.connectZones("Gate", "Lobby");
        venue.connectZones("Gate", "Cafe");
        venue.connectZones("Lobby", "Hall");

        // BFS visits the closer Cafe first. DFS finishes Lobby's branch first.
        assertEquals(List.of("Gate", "Lobby", "Cafe", "Hall"),
                venue.breadthFirstOrder("Gate"));
        assertEquals(List.of("Gate", "Lobby", "Hall", "Cafe"),
                venue.depthFirstOrder("Gate"));
    }

    @Test
    public void routeToTheStartingZoneContainsOnlyThatZone() {
        VenueGraph venue = new VenueGraph();
        venue.addZone("Gate");

        assertEquals(List.of("Gate"), venue.breadthFirstRoute("Gate", "Gate"));
    }

    @Test
    public void routeToADisconnectedZoneIsEmpty() {
        VenueGraph venue = new VenueGraph();
        venue.addZone("Gate");
        venue.addZone("Hall");

        // Both zones exist, but there is no walkway between them.
        assertTrue(venue.breadthFirstRoute("Gate", "Hall").isEmpty());
    }

    @Test
    public void routeToAnUnknownZoneIsEmpty() {
        VenueGraph venue = new VenueGraph();
        venue.addZone("Gate");

        assertTrue(venue.breadthFirstRoute("Gate", "Unknown").isEmpty());
    }
}