package app;

import model.Incident;

public class IncidentQueueTest {
    public static void main(String[] args) {
        IncidentQueue queue = new IncidentQueue();
        queue.addIncident(new Incident("A", "Gate", "Spill", "Low", "2026-12-09T09:00"));
        queue.addIncident(new Incident("B", "Gate", "Blocked exit", "High", "2026-12-09T10:00"));
        queue.addIncident(new Incident("C", "Lobby", "Medical report", "High", "2026-12-09T09:30"));

        // C and B have higher severity than A. C was reported before B.
        checkNext(queue, "C");
        checkNext(queue, "B");
        checkNext(queue, "A");

        if (queue.nextIncident() != null) {
            throw new AssertionError("Expected the queue to be empty.");
        }

        System.out.println("PASS: Severity, report time, and empty queue.");
    }

    private static void checkNext(IncidentQueue queue, String expectedId) {
        Incident incident = queue.nextIncident();

        if (incident == null || incident.getId().equals(expectedId) == false) {
            throw new AssertionError("Expected incident " + expectedId + ", got " + incident);
        }
    }
}