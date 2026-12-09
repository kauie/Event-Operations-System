package model;

public class Incident {

    private final String id;
    private String zoneId;
    private String description;
    private String severity;
    private String time;

    // Constructor
    public Incident(String id, String zoneId,
                    String description, String severity,
                    String time) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(
                "Incident ID cannot be empty."
            );
        }

        this.id = id;
        setZoneId(zoneId);
        setDescription(description);
        setSeverity(severity);
        setTime(time);
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getZoneId() {
        return zoneId;
    }

    public String getDescription() {
        return description;
    }

    public String getSeverity() {
        return severity;
    }

    public String getTime() {
        return time;
    }

    // Setters
    public void setZoneId(String zoneId) {
        if (zoneId == null || zoneId.isBlank()) {
            throw new IllegalArgumentException(
                "Zone ID cannot be empty."
            );
        }
        this.zoneId = zoneId;
    }

    public void setDescription(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException(
                "Incident description cannot be empty."
            );
        }
        this.description = description;
    }

    public void setSeverity(String severity) {
        if (severity == null || severity.isBlank()) {
            throw new IllegalArgumentException(
                "Incident severity cannot be empty."
            );
        }
        this.severity = severity.trim();
    }

    public void setTime(String time) {
        if (time == null || time.isBlank()) {
            throw new IllegalArgumentException(
                "Incident time cannot be empty."
            );
        }
        this.time = time;
    }

    @Override
    public String toString() {
        return "Incident{" +
                "id='" + id + '\'' +
                ", zoneId='" + zoneId + '\'' +
                ", description='" + description + '\'' +
                ", severity='" + severity + '\'' +
                ", time='" + time + '\'' +
                '}';
    }
}