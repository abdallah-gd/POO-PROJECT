package readings;

import enums.ReadingLevel;
import enums.MeasurementType;
import java.time.LocalDateTime;
import java.util.UUID;

public abstract class Reading {
    protected String id;
    protected String sensorId;
    protected LocalDateTime timestamp;
    protected ReadingLevel level;
    protected MeasurementType type;

    public Reading(String sensorId, MeasurementType type, ReadingLevel level) {
        this.id = UUID.randomUUID().toString();
        this.sensorId = sensorId;
        this.type = type;
        this.level = level;
        this.timestamp = LocalDateTime.now();
    }

    // Getters
    public String getId() { return id; }
    public String getSensorId() { return sensorId; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public ReadingLevel getLevel() { return level; }
    public MeasurementType getType() { return type; }

    // Each reading must be able to return a numeric value (for thresholds)
    public abstract double getNumericValue();
}