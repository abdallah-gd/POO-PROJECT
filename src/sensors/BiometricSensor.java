package sensors;

import enums.MeasurementType;
import enums.ReadingLevel;
import readings.NumericalReading;
import readings.Reading;
import java.util.Random;

public class BiometricSensor extends Sensor {
    private Random random = new Random();

    public BiometricSensor(String name, double intervalSeconds) {
        super(name, intervalSeconds);
    }

    @Override
    public Reading takeReading() {
        int heartRate = 40 + random.nextInt(100); // 40-140 bpm
        ReadingLevel level;
        if (heartRate < 50 || heartRate > 120) level = ReadingLevel.CRITICAL;
        else if (heartRate < 60 || heartRate > 100) level = ReadingLevel.WARNING;
        else level = ReadingLevel.NORMAL;

        NumericalReading reading = new NumericalReading(
            this.id, MeasurementType.HEART_RATE, level, heartRate, "bpm"
        );
        storeReading(reading);
        return reading;
    }
}