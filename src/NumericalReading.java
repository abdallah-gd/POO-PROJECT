
public class NumericalReading extends Reading {
    private double value;
    private String unit;   // e.g., "°C", "%", "pH"

    public NumericalReading(String sensorId, MeasurementType type, 
                            ReadingLevel level, double value, String unit) {
        super(sensorId, type, level);
        this.value = value;
        this.unit = unit;
    }

 
}