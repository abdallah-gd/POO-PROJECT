package sensors;

import enums.MeasurementType;
import enums.ReadingLevel;
import readings.NumericalReading;
import readings.Reading;
import java.util.Random;

public class EnvironmentalSensor extends Sensor {
    private Random random = new Random();

    public EnvironmentalSensor(String name, double intervalSeconds) {
        super(name, intervalSeconds);
    }

    @Override
    public Reading takeReading() {
        // Simulate temperature (°C) between -5 and 45
        double temp = -5 + random.nextDouble() * 50;
        ReadingLevel tempLevel = evaluateTemperature(temp);
        NumericalReading tempReading = new NumericalReading(
            this.id, MeasurementType.TEMPERATURE, tempLevel, temp, "°C"
        );

        // Simulate humidity (%) between 20 and 95
        double humidity = 20 + random.nextDouble() * 75;
        ReadingLevel humidityLevel = evaluateHumidity(humidity);
        NumericalReading humidityReading = new NumericalReading(
            this.id, MeasurementType.HUMIDITY, humidityLevel, humidity, "%"
        );

        // Store both readings (you could also return a composite reading, but we store each)
        storeReading(tempReading);
        storeReading(humidityReading);

        // For simplicity, return the temperature reading as the primary one.
        return tempReading;
    }

    private ReadingLevel evaluateTemperature(double temp) {
        if (temp < 0 || temp > 40) return ReadingLevel.CRITICAL;
        if (temp < 5 || temp > 35) return ReadingLevel.WARNING;
        return ReadingLevel.NORMAL;
    }

    private ReadingLevel evaluateHumidity(double hum) {
        if (hum < 30 || hum > 85) return ReadingLevel.CRITICAL;
        if (hum < 40 || hum > 75) return ReadingLevel.WARNING;
        return ReadingLevel.NORMAL;
    }
}