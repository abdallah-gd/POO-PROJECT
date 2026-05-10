package sensors;

import enums.MeasurementType;
import enums.ReadingLevel;
import readings.NumericalReading;
import readings.Reading;
import java.util.Random;

public class WaterSensor extends Sensor {
    private Random random = new Random();

    public WaterSensor(String name, double intervalSeconds) {
        super(name, intervalSeconds);
    }

    @Override
    public Reading takeReading() {
        // Simulate water level (0 to 100 cm)
        double waterLevel = random.nextDouble() * 100;
        ReadingLevel level;
        if (waterLevel < 10 || waterLevel > 90) level = ReadingLevel.CRITICAL;
        else if (waterLevel < 20 || waterLevel > 80) level = ReadingLevel.WARNING;
        else level = ReadingLevel.NORMAL;

        NumericalReading reading = new NumericalReading(
            this.id, MeasurementType.WATER_LEVEL, level, waterLevel, "cm"
        );
        storeReading(reading);
        return reading;
    }
}