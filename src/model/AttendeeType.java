package model;

public enum AttendeeType {
    VIP(1),
    PRIORITY(2),
    GENERAL(3);

    private final int priority;

    AttendeeType(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }
}
