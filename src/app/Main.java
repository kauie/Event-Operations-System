package app;

import bench.BenchmarkRunner;
import data.SampleData;
import graph.RouteHeuristic;
import graph.VenueGraph;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import model.Attendee;
import model.Event;
import model.Incident;
import model.Zone;

public class Main {
    private static final String ROUTE_DESTINATION = "General Area A";

    public static void main(String[] args) {
        VenueGraph venue = createDemoVenue();
        IncidentQueue incidents = new IncidentQueue();
        Event[] events = EventMenu.createDemoEvents();
        Attendee[] attendees = AttendeeMenu.createDemoAttendees();
        TicketMenu tickets = new TicketMenu();
        AdmissionMenu admission = new AdmissionMenu(tickets);
        Scanner input = new Scanner(System.in);
        int nextIncidentNumber = 1;

        while (true) {
            System.out.println();
            System.out.println("1. Show BFS visit order");
            System.out.println("2. Show DFS visit order");
            System.out.println("3. Suggest a crowd-aware route");
            System.out.println("4. Log an incident");
            System.out.println("5. Handle the next incident");
            System.out.println("6. Manage events");
            System.out.println("7. Manage attendees");
            System.out.println("8. Manage tickets");
            System.out.println("9. Manage admission");
            System.out.println("10. Register an attendee");
            System.out.println("11. Run sorting benchmark");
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
            } else if (choice.equals("4")) {
                // Use a new ID after each successfully logged report.
                if (logIncident(input, incidents, venue, "INC-" + nextIncidentNumber)) {
                    nextIncidentNumber++;
                }
            } else if (choice.equals("5")) {
                handleNextIncident(incidents);
            } else if (choice.equals("6")) {
                // Share the app's input and keep the same event records between visits.
                EventMenu.showMenu(input, events);
            } else if (choice.equals("7")) {
                // Keep attendee records in the same array between menu visits.
                AttendeeMenu.showMenu(input, attendees);
            } else if (choice.equals("8")) {
                // Share the main menu's input and keep the same ticket tree.
                tickets.showMenu(input);
            } else if (choice.equals("9")) {
                // Use the same attendees that the record menu displays.
                admission.showMenu(input, attendees);
            } else if (choice.equals("10")) {
                // Keep the updated records for both search and admission.
                attendees = AttendeeMenu.registerAttendee(input, attendees, tickets);
            } else if (choice.equals("11")) {
                // Run the same benchmark that can be launched from PowerShell.
                System.out.println("Running the sorting benchmark. This may take a moment.");
                BenchmarkRunner.main(new String[0]);
            } else if (choice.equals("0")) {
                break;
            } else {
                System.out.println("Please enter a number from 0 to 11.");
            }
        }

        input.close();
    }

    private static VenueGraph createDemoVenue() {
        VenueGraph venue = new VenueGraph();

        // Load the shared admission zones. Add public spaces for the venue map.
        for (Zone zone : SampleData.createZones()) {
            venue.addZone(zone.getName());
        }
        venue.addZone("Gate");
        venue.addZone("Lobby");
        venue.addZone("Cafe");
        venue.addZone("Patio");

        // Two public routes lead from Gate to General Area A.
        venue.connectZones("Gate", "Lobby");
        venue.connectZones("Lobby", ROUTE_DESTINATION);
        venue.connectZones("Gate", "Cafe");
        venue.connectZones("Cafe", "Patio");
        venue.connectZones("Patio", ROUTE_DESTINATION);

        // The A and B priority areas branch off public spaces.
        venue.connectZones("Lobby", "Priority Area A");
        venue.connectZones(ROUTE_DESTINATION, "VIP Area A");

        String generalAreaB = "General Area B";
        venue.connectZones("Patio", generalAreaB);
        venue.connectZones(generalAreaB, "Priority Area B");
        venue.connectZones(generalAreaB, "VIP Area B");
        return venue;
    }

    private static void showCrowdAwareRoute(VenueGraph venue) {
        HashMap<String, Integer> crowdLevels = new HashMap<>();
        crowdLevels.put("Lobby", 3);

        ArrayList<String> shortestRoute = venue.breadthFirstRoute("Gate", ROUTE_DESTINATION);
        ArrayList<String> quietRoute = venue.crowdAwareRoute("Gate", ROUTE_DESTINATION, crowdLevels);

        System.out.println("Shortest by walkways: " + shortestRoute);
        System.out.println("Crowd-aware route: " + quietRoute);
        System.out.println("Crowd-aware score: " + RouteHeuristic.routeCost(quietRoute, crowdLevels));
    }

    private static boolean logIncident(
            Scanner input, IncidentQueue incidents, VenueGraph venue, String id) {
        String zone = readLine(input, "Zone name (for example Gate): ");

        // Use the same zone names as navigation so reports refer to the venue map.
        if (venue.hasZone(zone) == false) {
            System.out.println("Unknown venue zone. Choose option 1 to see the zone names.");
            return false;
        }

        String description = readLine(input, "Description: ");
        String severity = readLine(input, "Severity (High Critical, Critical, High, Medium, Low): ");
        String time = readLine(input, "Report time (for example 2026-12-09T09:30): ");

        try {
            // The model checks required fields, and the queue checks severity and time.
            Incident incident = new Incident(id, zone, description, severity, time);
            incidents.addIncident(incident);
            System.out.println("Logged " + id + ".");
            return true;
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
            return false;
        }
    }

    private static void handleNextIncident(IncidentQueue incidents) {
        // The queue picks which report should be handled first.
        Incident incident = incidents.nextIncident();

        if (incident == null) {
            System.out.println("No incidents are waiting.");
        } else {
            System.out.println("Handling " + incident.getId() + " (" + incident.getSeverity() + ")"
                    + " at " + incident.getZoneId() + ": " + incident.getDescription());
        }
    }

    private static String readLine(Scanner input, String prompt) {
        System.out.print(prompt);

        if (input.hasNextLine() == false) {
            return "";
        }

        return input.nextLine().trim();
    }
}
