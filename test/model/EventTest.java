
package model;

public class EventTest {

    public static void main(String[] args) {

        // TEST 1: Create an event
        Event event = new Event(
            "E001",
            "Music Festival",
            "2026-12-20",
            "Cebu City",
            500
        );

        check(event != null, "Create event");

        // TEST 2: Getters
        check(event.getId().equals("E001"), "Get event ID");
        check(event.getName().equals("Music Festival"), "Get event name");
        check(event.getDate().equals("2026-12-20"), "Get event date");
        check(event.getVenue().equals("Cebu City"), "Get event venue");
        check(event.getCapacity() == 500, "Get event capacity");

        // TEST 3: Setters
        event.setName("Technology Conference");
        event.setDate("2026-12-25");
        event.setVenue("Cebu Convention Center");
        event.setCapacity(1000);

        check(
            event.getName().equals("Technology Conference"),
            "Update event name"
        );

        check(
            event.getDate().equals("2026-12-25"),
            "Update event date"
        );

        check(
            event.getVenue().equals("Cebu Convention Center"),
            "Update event venue"
        );

        check(
            event.getCapacity() == 1000,
            "Update event capacity"
        );

        // TEST 4: Capacity boundaries
        event.setCapacity(0);

        check(
            event.getCapacity() == 0,
            "Allow zero capacity"
        );

        // TEST 5: toString()
        String result = event.toString();

        check(
            result.contains("E001") &&
            result.contains("Technology Conference") &&
            result.contains("2026-12-25") &&
            result.contains("Cebu Convention Center") &&
            result.contains("0"),
            "Display event information"
        );

        // TEST 6: Reject invalid constructor values
        expectException(
            IllegalArgumentException.class,
            () -> new Event(null, "Festival", "2026-12-20", "Cebu", 100),
            "Reject null event ID"
        );

        expectException(
            IllegalArgumentException.class,
            () -> new Event(" ", "Festival", "2026-12-20", "Cebu", 100),
            "Reject blank event ID"
        );

        expectException(
            IllegalArgumentException.class,
            () -> new Event("E002", null, "2026-12-20", "Cebu", 100),
            "Reject null event name"
        );

        expectException(
            IllegalArgumentException.class,
            () -> new Event("E002", "Festival", "", "Cebu", 100),
            "Reject empty event date"
        );

        expectException(
            IllegalArgumentException.class,
            () -> new Event("E002", "Festival", "2026-12-20", null, 100),
            "Reject null event venue"
        );

        expectException(
            IllegalArgumentException.class,
            () -> new Event("E002", "Festival", "2026-12-20", "Cebu", -1),
            "Reject negative capacity"
        );

        // TEST 7: Reject invalid setter values
        expectException(
            IllegalArgumentException.class,
            () -> event.setName(" "),
            "Reject blank event name"
        );

        expectException(
            IllegalArgumentException.class,
            () -> event.setDate(null),
            "Reject null event date"
        );

        expectException(
            IllegalArgumentException.class,
            () -> event.setVenue(" "),
            "Reject blank event venue"
        );

        expectException(
            IllegalArgumentException.class,
            () -> event.setCapacity(-1),
            "Reject negative capacity"
        );

        System.out.println("\nAll tests passed!");
    }

    private static void check(boolean condition, String testName) {
        if (condition) {
            System.out.println("[PASSED] " + testName);
        } else {
            throw new AssertionError("[FAILED] " + testName);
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