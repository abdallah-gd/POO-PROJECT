package sensors;

import enums.SensorStatus;
import readings.Reading;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class Sensor implements ISuspendable {
    protected String id;
    protected String name;
    protected SensorStatus status;
    protected List<Reading> readingHistory;
    protected double readingIntervalSeconds;

    public Sensor(String name, double intervalSeconds) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.status = SensorStatus.ACTIVE;
        this.readingHistory = new ArrayList<>();
        this.readingIntervalSeconds = intervalSeconds;
    }

    public abstract Reading takeReading();

    @Override
    public void suspend() {
        this.status = SensorStatus.SUSPENDED;
    }

    @Override
    public void reactivate() {
        this.status = SensorStatus.ACTIVE;
    }

    @Override
    public boolean isActive() {
        return this.status == SensorStatus.ACTIVE;
    }

    public void markFaulty() {
        this.status = SensorStatus.FAULTY;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public SensorStatus getStatus() { return status; }
    public List<Reading> getReadingHistory() { return readingHistory; }
    public double getReadingIntervalSeconds() { return readingIntervalSeconds; }

    protected void storeReading(Reading reading) {
        readingHistory.add(reading);
    }
}