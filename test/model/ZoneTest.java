
package model;

public class ZoneTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void check(String testName, boolean condition) {
        if (condition) {
            System.out.println("[PASSED] " + testName);
            passed++;
        } else {
            System.out.println("[FAILED] " + testName);
            failed++;
        }
    }

    public static void expectException(
            String testName,
            Runnable action) {

        try {
            action.run();
            System.out.println("[FAILED] " + testName
                    + " - Exception was not thrown");
            failed++;
        } catch (IllegalArgumentException e) {
            System.out.println("[PASSED] " + testName);
            passed++;
        }
    }

    public static void main(String[] args) {

        System.out.println("===== ZONE TEST =====");

        // 1. Constructor and getters
        Zone zone = new Zone(1, "VIP Zone", 3);

        check("Create zone", zone != null);
        check("Get zone ID", zone.getId() == 1);
        check("Get zone name",
                zone.getName().equals("VIP Zone"));
        check("Get zone capacity", zone.getCapacity() == 3);
        check("Initial occupancy is zero",
                zone.getCurrentOccupancy() == 0);
        check("Default zone is open to all",
                zone.getRestrictedTo() == null);

        // 2. Capacity checks
        check("Zone initially has space", zone.hasSpace());
        check("Zone is initially not full", !zone.isFull());

        // 3. Entry checks
        check("First person can enter", zone.enter());
        check("Second person can enter", zone.enter());
        check("Third person can enter", zone.enter());

        check("Occupancy becomes three",
                zone.getCurrentOccupancy() == 3);
        check("Zone becomes full", zone.isFull());
        check("Zone has no more space", !zone.hasSpace());

        check("Cannot enter when full", !zone.enter());

        // 4. Leaving checks
        check("Person can leave", zone.leave());
        check("Occupancy decreases to two",
                zone.getCurrentOccupancy() == 2);
        check("Zone has space after someone leaves",
                zone.hasSpace());

        // 5. Attendee type restrictions
        Zone restrictedZone =
                new Zone(2, "Priority Zone", 5,
                        AttendeeType.PRIORITY);

        check("VIP can enter Priority Zone",
                restrictedZone.canEnter(AttendeeType.VIP));

        check("Priority can enter Priority Zone",
                restrictedZone.canEnter(AttendeeType.PRIORITY));

        check("General cannot enter Priority Zone",
                !restrictedZone.canEnter(AttendeeType.GENERAL));

        // 6. Invalid capacity
        expectException("Reject zero capacity",
                () -> new Zone(3, "Invalid Zone", 0));

        expectException("Reject negative capacity",
                () -> new Zone(4, "Invalid Zone", -5));

        // 7. Cannot leave an empty zone
        Zone emptyZone = new Zone(5, "Empty Zone", 2);

        check("Cannot leave an empty zone",
                !emptyZone.leave());

        check("Empty zone occupancy remains zero",
                emptyZone.getCurrentOccupancy() == 0);

        // 8. toString()
        check("toString contains zone name",
                zone.toString().contains("VIP Zone"));

        System.out.println("\n===== TEST SUMMARY =====");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));

        if (failed == 0) {
            System.out.println("\nALL TESTS PASSED!");
        } else {
            System.out.println("\nSOME TESTS FAILED!");
        }
    }
}