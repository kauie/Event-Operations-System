
package model;

public class IncidentTest {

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

        System.out.println("===== INCIDENT TEST =====");

        // 1. Constructor and getters
        Incident incident = new Incident(
                "INC001",
                "ZONE001",
                "Medical assistance required",
                " HIGH ",
                "10:30 AM"
        );

        check("Create incident", incident != null);
        check("Get incident ID",
                incident.getId().equals("INC001"));
        check("Get zone ID",
                incident.getZoneId().equals("ZONE001"));
        check("Get description",
                incident.getDescription().equals(
                        "Medical assistance required"));
        check("Get severity and trim spaces",
                incident.getSeverity().equals("HIGH"));
        check("Get time",
                incident.getTime().equals("10:30 AM"));

        // 2. Setter tests
        incident.setZoneId("ZONE002");
        check("Update zone ID",
                incident.getZoneId().equals("ZONE002"));

        incident.setDescription("Power interruption");
        check("Update description",
                incident.getDescription().equals(
                        "Power interruption"));

        incident.setSeverity(" LOW ");
        check("Update severity and trim spaces",
                incident.getSeverity().equals("LOW"));

        incident.setTime("11:45 AM");
        check("Update time",
                incident.getTime().equals("11:45 AM"));

        // 3. Invalid constructor inputs
        expectException("Reject null incident ID",
                () -> new Incident(
                        null, "ZONE001", "Description",
                        "HIGH", "10:30 AM"));

        expectException("Reject empty incident ID",
                () -> new Incident(
                        " ", "ZONE001", "Description",
                        "HIGH", "10:30 AM"));

        expectException("Reject null zone ID",
                () -> new Incident(
                        "INC002", null, "Description",
                        "HIGH", "10:30 AM"));

        expectException("Reject empty description",
                () -> new Incident(
                        "INC002", "ZONE001", " ",
                        "HIGH", "10:30 AM"));

        expectException("Reject null severity",
                () -> new Incident(
                        "INC002", "ZONE001", "Description",
                        null, "10:30 AM"));

        expectException("Reject empty time",
                () -> new Incident(
                        "INC002", "ZONE001", "Description",
                        "HIGH", " "));

        // 4. Invalid setter inputs
        expectException("Reject empty zone ID",
                () -> incident.setZoneId(""));

        expectException("Reject null description",
                () -> incident.setDescription(null));

        expectException("Reject empty severity",
                () -> incident.setSeverity(" "));

        expectException("Reject null time",
                () -> incident.setTime(null));

        // 5. toString()
        check("toString contains incident ID",
                incident.toString().contains("INC001"));

        check("toString contains description",
                incident.toString().contains("Power interruption"));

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