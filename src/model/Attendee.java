package model;

public class Attendee {

    private String id;
    private String name;
    private String ticketId;
    private AttendeeType ticketType;
    private String status;

    public Attendee(String id, String name,
                    String ticketId,
                    AttendeeType ticketType,
                    String status) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(
                "Attendee ID cannot be empty."
            );
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Attendee name cannot be empty."
            );
        }

        if (ticketId == null || ticketId.isBlank()) {
            throw new IllegalArgumentException(
                "Ticket ID cannot be empty."
            );
        }

        if (ticketType == null) {
            throw new IllegalArgumentException(
                "Ticket type cannot be null."
            );
        }

        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException(
                "Attendee status cannot be empty."
            );
        }

        this.id = id;
        this.name = name;
        this.ticketId = ticketId;
        this.ticketType = ticketType;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTicketId() {
        return ticketId;
    }

    public AttendeeType getTicketType() {
        return ticketType;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Attendee{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", ticketId='" + ticketId + '\'' +
                ", ticketType=" + ticketType +
                ", status='" + status + '\'' +
                '}';
    }
}