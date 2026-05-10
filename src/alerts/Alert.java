package alerts;

import enums.AlertStatus;
import enums.SeverityLevel;
import readings.Reading;
import java.time.LocalDateTime;
import java.util.UUID;

public class Alert {
    private String id;
    private String sensorId;
    private String message;
    private SeverityLevel severity;
    private AlertStatus status;
    private LocalDateTime timestamp;
    private Reading triggeringReading; // optional: keep reference

    public Alert(String sensorId, SeverityLevel severity, String message, Reading reading) {
        this.id = UUID.randomUUID().toString();
        this.sensorId = sensorId;
        this.severity = severity;
        this.message = message;
        this.status = AlertStatus.ACTIVE;
        this.timestamp = LocalDateTime.now();
        this.triggeringReading = reading;
    }

    // Getters and setters
    public String getId() { return id; }
    public String getSensorId() { return sensorId; }
    public String getMessage() { return message; }
    public SeverityLevel getSeverity() { return severity; }
    public AlertStatus getStatus() { return status; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public Reading getTriggeringReading() { return triggeringReading; }

    public void acknowledge() { this.status = AlertStatus.ACKNOWLEDGED; }
    public void dismiss() { this.status = AlertStatus.DISMISSED; }
}