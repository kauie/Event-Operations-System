package app;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;
import model.Attendee;
import model.AttendeeType;

class AttendeeMenu {
    static Attendee[] createDemoAttendees() {
        // The order makes it easy to test the difference between the searches.
        return new Attendee[] {
            new Attendee("A03", "Carla Reyes", "T03", AttendeeType.GENERAL, "Registered"),
            new Attendee("A01", "Ana Cruz", "T01", AttendeeType.VIP, "Registered"),
            new Attendee("A02", "Ben Santos", "T02", AttendeeType.PRIORITY, "Registered")
        };
    }

    static void showMenu(Scanner input, Attendee[] attendees) {
        // Reuse the same algorithms and menus used for event records.
        RecordMenu<Attendee> menu =
                new RecordMenu<>("attendee", "A02", Attendee::getId, Attendee::getName);
        menu.showMenu(input, attendees);
    }

    static Attendee[] registerAttendee(Scanner input, Attendee[] attendees) {
        String id = readLine(input, "Attendee ID (for example A04): ").toUpperCase(Locale.ROOT);
        if (id.isEmpty()) {
            System.out.println("Attendee ID is required.");
            return attendees;
        }

        for (Attendee attendee : attendees) {
            if (attendee.getId().equalsIgnoreCase(id)) {
                System.out.println("That attendee ID is already registered.");
                return attendees;
            }
        }

        String name = readLine(input, "Attendee name: ");
        if (name.isEmpty()) {
            System.out.println("Attendee name is required.");
            return attendees;
        }

        String ticketId = readLine(input, "Ticket ID (for example T04): ").toUpperCase(Locale.ROOT);
        if (ticketId.isEmpty()) {
            System.out.println("Ticket ID is required.");
            return attendees;
        }

        for (Attendee attendee : attendees) {
            if (attendee.getTicketId().equalsIgnoreCase(ticketId)) {
                System.out.println("That ticket ID is already assigned to an attendee.");
                return attendees;
            }
        }

        System.out.println("1. General  2. Priority  3. VIP");
        String choice = readLine(input, "Choose a ticket type: ");
        AttendeeType type;
        if (choice.equals("1")) {
            type = AttendeeType.GENERAL;
        } else if (choice.equals("2")) {
            type = AttendeeType.PRIORITY;
        } else if (choice.equals("3")) {
            type = AttendeeType.VIP;
        } else {
            System.out.println("Please enter a ticket type from 1 to 3.");
            return attendees;
        }

        Attendee attendee = new Attendee(id, name, ticketId, type, "Registered");

        // Copy the existing records into an array with room for one more.
        Attendee[] updatedAttendees = Arrays.copyOf(attendees, attendees.length + 1);
        updatedAttendees[attendees.length] = attendee;

        System.out.println("Registered " + attendee.getName() + " (" + attendee.getId() + ").");
        return updatedAttendees;
    }

    private static String readLine(Scanner input, String prompt) {
        System.out.print(prompt);
        if (input.hasNextLine() == false) {
            return "";
        }
        return input.nextLine().trim();
    }
}
