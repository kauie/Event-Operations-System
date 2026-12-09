package model;

public class Zone {
    private final int id;
    private final String name;
    private final int capacity;
    private final AttendeeType minimumType; // best-served type that may enter; null = open to all
    private int currentOccupancy;

    public Zone(int id, String name, int capacity) {
        this(id, name, capacity, null);
    }

    /** restrictedTo: if not null, only people with this type OR higher priority may enter. */
    public Zone(int id, String name, int capacity, AttendeeType restrictedTo) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.minimumType = restrictedTo;
        this.currentOccupancy = 0;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public int getCurrentOccupancy() { return currentOccupancy; }
    public AttendeeType getRestrictedTo() { return minimumType; }

    public boolean hasSpace() {
        return currentOccupancy < capacity;
    }

    public boolean isFull() {
        return !hasSpace();
    }

    /** True if this attendee type is allowed in this zone. */
    public boolean canEnter(AttendeeType type) {
        if (minimumType == null) return true;
        return type.getPriority() <= minimumType.getPriority();
    }

    /** Lets one person in. Returns false if the zone is full. */
    public boolean enter() {
        if (isFull()) return false;
        currentOccupancy++;
        return true;
    }

    /** Lets one person out. Returns false if the zone is already empty. */
    public boolean leave() {
        if (currentOccupancy == 0) return false;
        currentOccupancy--;
        return true;
    }

    @Override
    public String toString() {
        return "Zone{id=" + id + ", name='" + name + "', occupancy="
                + currentOccupancy + "/" + capacity
                + (minimumType != null ? ", restrictedTo=" + minimumType : "") + "}";
    }
}
