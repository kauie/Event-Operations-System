package model;

public class AdminAction {

    private final String type;
    private final String target;
    private final Object previousValue;

    public AdminAction(String type, String target,
                       Object previousValue) {

        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException(
                "Action type cannot be empty."
            );
        }

        if (target == null || target.isBlank()) {
            throw new IllegalArgumentException(
                "Action target cannot be empty."
            );
        }

        this.type = type;
        this.target = target;
        this.previousValue = previousValue;
    }

    public String getType() {
        return type;
    }

    public String getTarget() {
        return target;
    }

    public Object getPreviousValue() {
        return previousValue;
    }

    @Override
    public String toString() {
        return "AdminAction{" +
                "type='" + type + '\'' +
                ", target='" + target + '\'' +
                ", previousValue=" + previousValue +
                '}';
    }
}
