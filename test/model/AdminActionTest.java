
package model;

public class AdminActionTest {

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
            String testName, Runnable action) {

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

        System.out.println("===== ADMIN ACTION TEST =====");

        // 1. Constructor and getters
        AdminAction action = new AdminAction(
                "UPDATE",
                "Event Capacity",
                100
        );

        check("Create admin action", action != null);
        check("Get action type",
                action.getType().equals("UPDATE"));
        check("Get action target",
                action.getTarget().equals("Event Capacity"));
        check("Get previous value",
                action.getPreviousValue().equals(100));

        // 2. Different previous value types
        AdminAction stringAction = new AdminAction(
                "UPDATE", "Event Name", "Old Event Name");

        check("Accept String previous value",
                stringAction.getPreviousValue()
                        .equals("Old Event Name"));

        AdminAction booleanAction = new AdminAction(
                "UPDATE", "Event Status", true);

        check("Accept Boolean previous value",
                booleanAction.getPreviousValue().equals(true));

        AdminAction nullAction = new AdminAction(
                "CREATE", "New Event", null);

        check("Accept null previous value",
                nullAction.getPreviousValue() == null);

        // 3. Invalid constructor inputs
        expectException("Reject null action type",
                () -> new AdminAction(
                        null, "Event Capacity", 100));

        expectException("Reject empty action type",
                () -> new AdminAction(
                        " ", "Event Capacity", 100));

        expectException("Reject null action target",
                () -> new AdminAction(
                        "UPDATE", null, 100));

        expectException("Reject empty action target",
                () -> new AdminAction(
                        "UPDATE", " ", 100));

        // 4. toString()
        check("toString contains action type",
                action.toString().contains("UPDATE"));

        check("toString contains action target",
                action.toString().contains("Event Capacity"));

        check("toString contains previous value",
                action.toString().contains("100"));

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