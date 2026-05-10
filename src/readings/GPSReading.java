package readings;

import enums.MeasurementType;
import enums.ReadingLevel;

public class GPSReading extends Reading {
    private double latitude;
    private double longitude;

    public GPSReading(String sensorId, ReadingLevel level, 
                      double latitude, double longitude) {
        super(sensorId, MeasurementType.LATITUDE, level); // primary type is latitude
        this.latitude = latitude;
        this.longitude = longitude;
    }

    @Override
    public double getNumericValue() {
        // Could return distance from a reference point; here we return latitude as default.
        return latitude;
    }

    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
}