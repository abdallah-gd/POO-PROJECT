package readings;

import enums.MeasurementType;
import enums.ReadingLevel;

public class NumericalReading extends Reading {
    private double value;
    private String unit;   // e.g., "°C", "%", "pH"

    public NumericalReading(String sensorId, MeasurementType type, 
                            ReadingLevel level, double value, String unit) {
        super(sensorId, type, level);
        this.value = value;
        this.unit = unit;
    }

    @Override
    public double getNumericValue() {
        return value;
    }

    public String getUnit() { return unit; }
    public void setValue(double value) { this.value = value; }
}