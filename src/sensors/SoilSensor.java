package sensors;

import enums.MeasurementType;
import enums.ReadingLevel;
import readings.NumericalReading;
import readings.Reading;
import java.util.Random;

public class SoilSensor extends Sensor {
    private Random random = new Random();

    public SoilSensor(String name, double intervalSeconds) {
        super(name, intervalSeconds);
    }

    @Override
    public Reading takeReading() {
        double moisture = 10 + random.nextDouble() * 80; // 10% to 90%
        ReadingLevel level;
        if (moisture < 20 || moisture > 80) level = ReadingLevel.CRITICAL;
        else if (moisture < 30 || moisture > 70) level = ReadingLevel.WARNING;
        else level = ReadingLevel.NORMAL;

        NumericalReading reading = new NumericalReading(
            this.id, MeasurementType.SOIL_MOISTURE, level, moisture, "%"
        );
        storeReading(reading);
        return reading;
    }
}