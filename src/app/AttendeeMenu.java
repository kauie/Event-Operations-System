package app;

import data.SampleData;
import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;
import model.Attendee;
import model.AttendeeType;

class AttendeeMenu {
    static Attendee[] createDemoAttendees() {
        // Search and admission start with the same shared attendee records.
        return SampleData.createAttendees().toArray(new Attendee[0]);
    }

    static void showMenu(Scanner input, Attendee[] attendees) {
        // Reuse the same algorithms and menus used for event records.
        RecordMenu<Attendee> menu =
                new RecordMenu<>("attendee", "2", Attendee::getId, Attendee::getName);
        menu.showMenu(input, attendees);
    }

    static Attendee[] registerAttendee(
            Scanner input, Attendee[] attendees, TicketMenu tickets) {
        String id = readLine(input, "Attendee ID (for example 21): ").toUpperCase(Locale.ROOT);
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

        String ticketInput = readLine(input, "Ticket ID (for example 21): ");
        if (ticketInput.isEmpty()) {
            System.out.println("Ticket ID is required.");
            return attendees;
        }

        int ticketNumber = tickets.findExistingTicketId(ticketInput);
        if (ticketNumber == 0) {
            System.out.println("Ticket ID " + ticketInput + " was not found in inventory.");
            return attendees;
        }

        // Store the numeric ID in a standard form so 04 and 4 count as one ticket.
        String ticketId = Integer.toString(ticketNumber);

        for (Attendee attendee : attendees) {
            if (attendee.getTicketId().equals(ticketId)) {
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
