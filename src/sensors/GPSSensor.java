package sensors;

import enums.ReadingLevel;
import readings.GPSReading;
import readings.Reading;
import java.util.Random;

public class GPSSensor extends Sensor {
    private Random random = new Random();
    private double homeLat = 36.0;
    private double homeLon = 3.0;

    public GPSSensor(String name, double intervalSeconds) {
        super(name, intervalSeconds);
    }

    @Override
    public Reading takeReading() {
        // Simulate small movement around home location
        double lat = homeLat + (random.nextDouble() - 0.5) * 0.02;
        double lon = homeLon + (random.nextDouble() - 0.5) * 0.02;

        // Calculate distance from home (simple Euclidean approximation for demo)
        double distance = Math.hypot(lat - homeLat, lon - homeLon) * 111000; // roughly meters
        ReadingLevel level;
        if (distance > 500) level = ReadingLevel.CRITICAL;
        else if (distance > 200) level = ReadingLevel.WARNING;
        else level = ReadingLevel.NORMAL;

        GPSReading reading = new GPSReading(this.id, level, lat, lon);
        storeReading(reading);
        return reading;
    }
}