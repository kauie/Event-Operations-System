
package model;

public class AttendeeTest {

    public static void main(String[] args) {

        // TEST 1: Create an attendee
        Attendee attendee = new Attendee(
            "A001",
            "John Doe",
            "T001",
            AttendeeType.VIP,
            "REGISTERED"
        );

        check(attendee != null, "Create attendee");

        // TEST 2: Getters
        check(
            attendee.getId().equals("A001"),
            "Get attendee ID"
        );

        check(
            attendee.getName().equals("John Doe"),
            "Get attendee name"
        );

        check(
            attendee.getTicketId().equals("T001"),
            "Get ticket ID"
        );

        check(
            attendee.getTicketType() == AttendeeType.VIP,
            "Get ticket type"
        );

        check(
            attendee.getStatus().equals("REGISTERED"),
            "Get attendee status"
        );

        // TEST 3: toString()
        String result = attendee.toString();

        check(
            result.contains("A001") &&
            result.contains("John Doe") &&
            result.contains("T001") &&
            result.contains("VIP") &&
            result.contains("REGISTERED"),
            "Display attendee information"
        );

        // TEST 4: Reject invalid ID
        expectException(
            IllegalArgumentException.class,
            () -> new Attendee(
                null, "John Doe", "T001",
                AttendeeType.VIP, "REGISTERED"
            ),
            "Reject null ID"
        );

        expectException(
            IllegalArgumentException.class,
            () -> new Attendee(
                " ", "John Doe", "T001",
                AttendeeType.VIP, "REGISTERED"
            ),
            "Reject blank ID"
        );

        // TEST 5: Reject invalid name
        expectException(
            IllegalArgumentException.class,
            () -> new Attendee(
                "A001", "", "T001",
                AttendeeType.VIP, "REGISTERED"
            ),
            "Reject empty name"
        );

        // TEST 6: Reject invalid ticket ID
        expectException(
            IllegalArgumentException.class,
            () -> new Attendee(
                "A001", "John Doe", null,
                AttendeeType.VIP, "REGISTERED"
            ),
            "Reject null ticket ID"
        );

        // TEST 7: Reject null ticket type
        expectException(
            IllegalArgumentException.class,
            () -> new Attendee(
                "A001", "John Doe", "T001",
                null, "REGISTERED"
            ),
            "Reject null ticket type"
        );

        // TEST 8: Reject invalid status
        expectException(
            IllegalArgumentException.class,
            () -> new Attendee(
                "A001", "John Doe", "T001",
                AttendeeType.VIP, null
            ),
            "Reject null status"
        );

        expectException(
            IllegalArgumentException.class,
            () -> new Attendee(
                "A001", "John Doe", "T001",
                AttendeeType.VIP, " "
            ),
            "Reject blank status"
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