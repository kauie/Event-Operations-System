package model;

import eventsystem.structures.MyLinkedList;
import java.time.LocalTime;

public class Attendee {
    
    public enum Status { REGISTERED, QUEUED, ADMITTED }

    private final int id;
    private final String name;
    private final AttendeeType type;
    private final int eventId;
    private final int ticketId;
    private Status status = Status.REGISTERED;
    private int arrivalOrder;                       
    private final MyLinkedList<String> activity = new MyLinkedList<>();

    public Attendee(int id, String name, AttendeeType type, int eventId, int ticketId) {
        if (id <= 0 || eventId <= 0 || ticketId <= 0) {
            throw new IllegalArgumentException("IDs must be positive numbers.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Attendee type cannot be null.");
        }
        this.id = id;
        this.name = name.trim();
        this.type = type;
        this.eventId = eventId;
        this.ticketId = ticketId;
    }

    public static Attendee probeId(int id) {
        return new Attendee(id, "probe", AttendeeType.GENERAL, 1, 1);
    }

    public static Attendee probeName(String name) {
        return new Attendee(1, name, AttendeeType.GENERAL, 1, 1);
    }

    public void addActivity(String message) {
        activity.addLast("[" + LocalTime.now().withNano(0) + "] " + message);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public AttendeeType getType() { return type; }
    public int getEventId() { return eventId; }
    public int getTicketId() { return ticketId; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public int getArrivalOrder() { return arrivalOrder; }
    public void setArrivalOrder(int arrivalOrder) { this.arrivalOrder = arrivalOrder; }
    public MyLinkedList<String> getActivity() { return activity; }

    @Override
    public String toString() {
        return String.format("#%d  %-18s %-8s event %d  ticket T-%d  %s",
                id, name, type, eventId, ticketId, status);
    }
}
