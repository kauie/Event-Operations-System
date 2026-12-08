package model;

public class AdminAction {
    public enum Type { REGISTER, CANCEL }

    private final Type type;
    private final Attendee attendee;

    public AdminAction(Type type, Attendee attendee) {
        if (type == null || attendee == null) {
            throw new IllegalArgumentException("Type and attendee are required.");
        }
        this.type = type;
        this.attendee = attendee;
    }

    public Type getType() { return type; }
    public Attendee getAttendee() { return attendee; }

    @Override
    public String toString() {
        return type + " " + attendee.getName();
    }

}
