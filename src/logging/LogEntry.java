package logging;

import java.time.LocalDateTime;

public class LogEntry {
    private final LocalDateTime timestamp;
    private final String userId;
    private final String role;
    private final String resourceName;
    private final String action;
    private final String decision;

    public LogEntry(String userId, String role, String resourceName, String action, String decision) {
        this.timestamp = LocalDateTime.now();
        this.userId = userId;
        this.role = role;
        this.resourceName = resourceName;
        this.action = action;
        this.decision = decision;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getUserId() {
        return userId;
    }

    public String getRole() {
        return role;
    }

    public String getResourceName() {
        return resourceName;
    }

    public String getAction() {
        return action;
    }

    public String getDecision() {
        return decision;
    }

    @Override
    public String toString() {
        return timestamp + " | " + userId + " | " + role + " | "
                + resourceName + " | " + action + " | " + decision;
    }
}