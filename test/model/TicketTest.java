
package model;

public class TicketTest {

    public static void main(String[] args) {

        // TEST 1: Create a ticket
        Ticket ticket = new Ticket(
            101, 1, 201, 301, 250.50
        );

        check(ticket != null, "Create ticket");

        // TEST 2: Getters
        check(ticket.getId() == 101, "Get ticket ID");
        check(ticket.getEventId() == 1, "Get event ID");
        check(ticket.getAttendeeId() == 201, "Get attendee ID");
        check(ticket.getZoneId() == 301, "Get zone ID");

        check(
            ticket.getPrice() == 250.50,
            "Get ticket price"
        );

        // TEST 3: Initial check-in state
        check(
            !ticket.isCheckedIn(),
            "Initially not checked in"
        );

        // TEST 4: Check-in operation
        check(
            ticket.checkIn(),
            "First check-in succeeds"
        );

        check(
            ticket.isCheckedIn(),
            "Ticket marked as checked in"
        );

        check(
            !ticket.checkIn(),
            "Prevent duplicate check-in"
        );

        // TEST 5: Zero price
        Ticket freeTicket = new Ticket(
            102, 1, 202, 302, 0.0
        );

        check(
            freeTicket.getPrice() == 0.0,
            "Allow zero ticket price"
        );

        // TEST 6: toString()
        String result = ticket.toString();

        check(
            result.contains("101") &&
            result.contains("250.50") &&
            result.contains("checkedIn=true"),
            "Display ticket information"
        );

        // TEST 7: Reject negative price
        expectException(
            IllegalArgumentException.class,
            () -> new Ticket(103, 1, 203, 303, -1.0),
            "Reject negative ticket price"
        );

        System.out.println("\nAll tests passed!");
    }

    private static void check(
        boolean condition,
        String testName
    ) {
        if (condition) {
            System.out.println("[PASSED] " + testName);
        } else {
            throw new AssertionError(
                "[FAILED] " + testName
            );
        }
    }

    private static void expectException(
        Class<? extends Throwable> expected,
        Runnable action,
        String testName
    ) {
        try {
            action.run();
        } catch (Throwable error) {
            if (expected.isInstance(error)) {
                System.out.println("[PASSED] " + testName);
                return;
            }

            throw new AssertionError(
                "[FAILED] " + testName +
                " - Unexpected exception: " + error
            );
        }

        throw new AssertionError(
            "[FAILED] " + testName +
            " - Expected exception was not thrown."
        );
    }
}
