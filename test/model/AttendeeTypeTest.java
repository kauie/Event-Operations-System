
package model;

public class AttendeeTypeTest {

    public static void main(String[] args) {

        // TEST 1: Check enum values
        check(
            AttendeeType.VIP != null,
            "VIP enum exists"
        );

        check(
            AttendeeType.PRIORITY != null,
            "PRIORITY enum exists"
        );

        check(
            AttendeeType.GENERAL != null,
            "GENERAL enum exists"
        );

        // TEST 2: Check priority values
        check(
            AttendeeType.VIP.getPriority() == 1,
            "VIP priority"
        );

        check(
            AttendeeType.PRIORITY.getPriority() == 2,
            "PRIORITY priority"
        );

        check(
            AttendeeType.GENERAL.getPriority() == 3,
            "GENERAL priority"
        );

        // TEST 3: Check enum names
        check(
            AttendeeType.VIP.name().equals("VIP"),
            "VIP name"
        );

        check(
            AttendeeType.PRIORITY.name().equals("PRIORITY"),
            "PRIORITY name"
        );

        check(
            AttendeeType.GENERAL.name().equals("GENERAL"),
            "GENERAL name"
        );

        // TEST 4: Check enum count
        check(
            AttendeeType.values().length == 3,
            "Correct number of enum values"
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
}