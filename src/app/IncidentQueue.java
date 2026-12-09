package app;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.PriorityQueue;
import model.Incident;

public class IncidentQueue {
    private final PriorityQueue<Incident> incidents =
            new PriorityQueue<>(new IncidentComparator());

    public void addIncident(Incident incident) {
        if (incident == null) {
            throw new IllegalArgumentException("Incident is required.");
        }

        // Check the severity and time before adding the report.
        severityRank(incident.getSeverity());
        try {
            LocalDateTime.parse(incident.getTime().trim());
        } catch (DateTimeParseException error) {
            throw new IllegalArgumentException("Use a report time like 2026-12-09T09:30.", error);
        }

        // Store a copy so later edits cannot change its place in the queue.
        Incident report = new Incident(incident.getId(), incident.getZoneId(),
                incident.getDescription(), incident.getSeverity(), incident.getTime().trim());
        incidents.add(report);
    }

    public Incident nextIncident() {
        // poll removes the first report and returns null if the queue is empty.
        return incidents.poll();
    }

    private static int severityRank(String severity) {
        if (severity.equalsIgnoreCase("Critical")) {
            return 4;
        }
        if (severity.equalsIgnoreCase("High")) {
            return 3;
        }
        if (severity.equalsIgnoreCase("Medium")) {
            return 2;
        }
        if (severity.equalsIgnoreCase("Low")) {
            return 1;
        }

        throw new IllegalArgumentException("Severity must be Critical, High, Medium, or Low.");
    }

    private static class IncidentComparator implements Comparator<Incident> {
        @Override
        public int compare(Incident first, Incident second) {
            int firstRank = severityRank(first.getSeverity());
            int secondRank = severityRank(second.getSeverity());

            // Reverse the rank comparison so higher severity comes first.
            if (firstRank != secondRank) {
                return Integer.compare(secondRank, firstRank);
            }

            // If severity ties, the earlier report comes first.
            LocalDateTime firstTime = LocalDateTime.parse(first.getTime());
            LocalDateTime secondTime = LocalDateTime.parse(second.getTime());
            return firstTime.compareTo(secondTime);
        }
    }
}