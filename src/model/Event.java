package model;

public class Event {

    private final String id;
    private String name;
    private String date;
    private String venue;
    private int capacity;

    // Constructor
    public Event(String id, String name, String date,
                 String venue, int capacity) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(
                "Event ID cannot be empty."
            );
        }

        this.id = id;
        setName(name);
        setDate(date);
        setVenue(venue);
        setCapacity(capacity);
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getVenue() {
        return venue;
    }

    public int getCapacity() {
        return capacity;
    }

    // Setters
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Event name cannot be empty."
            );
        }
        this.name = name;
    }

    public void setDate(String date) {
        if (date == null || date.isBlank()) {
            throw new IllegalArgumentException(
                "Event date cannot be empty."
            );
        }
        this.date = date;
    }

    public void setVenue(String venue) {
        if (venue == null || venue.isBlank()) {
            throw new IllegalArgumentException(
                "Event venue cannot be empty."
            );
        }
        this.venue = venue;
    }

    public void setCapacity(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException(
                "Event capacity cannot be negative."
            );
        }
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "Event{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", date='" + date + '\'' +
                ", venue='" + venue + '\'' +
                ", capacity=" + capacity +
                '}';
    }
}