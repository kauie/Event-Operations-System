package model;

public enum AttendeeType {
    VIP(1),
    PRIORITY(2),     
    GENERAL(3);

    private final int priorityLevel;

    AttendeeType(int priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    public boolean usesPriorityLine() {
        return this != GENERAL;
    }
}
