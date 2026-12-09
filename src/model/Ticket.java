package model;

public class Ticket {
    private final int id;
    private final int eventId;
    private final int attendeeId;
    private final int zoneId;
    private final double price;
    private boolean checkedIn;

    public Ticket(int id, int eventId, int attendeeId, int zoneId, double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.id = id;
        this.eventId = eventId;
        this.attendeeId = attendeeId;
        this.zoneId = zoneId;
        this.price = price;
        this.checkedIn = false;
    }

    public int getId() { return id; }
    public int getEventId() { return eventId; }
    public int getAttendeeId() { return attendeeId; }
    public int getZoneId() { return zoneId; }
    public double getPrice() { return price; }
    public boolean isCheckedIn() { return checkedIn; }

    /** Marks the ticket as used. Returns false if it was already used. */
    public boolean checkIn() {
        if (checkedIn) return false;
        checkedIn = true;
        return true;
    }

    @Override
    public String toString() {
        return "Ticket{id=" + id + ", event=" + eventId + ", attendee=" + attendeeId
                + ", zone=" + zoneId + ", price=" + String.format("%.2f", price)
                + ", checkedIn=" + checkedIn + "}";
    }
}
