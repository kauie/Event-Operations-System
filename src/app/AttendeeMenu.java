package app;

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
}
