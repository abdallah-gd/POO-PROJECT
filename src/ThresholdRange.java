package util;

import enums.ReadingLevel;
import enums.SeverityLevel;

public class ThresholdRange {
    private double warningMin;
    private double warningMax;
    private double criticalMin;
    private double criticalMax;

    public ThresholdRange(double warningMin, double warningMax, 
                          double criticalMin, double criticalMax) {
        this.warningMin = warningMin;
        this.warningMax = warningMax;
        this.criticalMin = criticalMin;
        this.criticalMax = criticalMax;
    }

    public ReadingLevel evaluate(double value) {
        if (value < criticalMin || value > criticalMax) return ReadingLevel.CRITICAL;
        if (value < warningMin || value > warningMax) return ReadingLevel.WARNING;
        return ReadingLevel.NORMAL;
    }

    public SeverityLevel toSeverity(ReadingLevel level) {
        if (level == ReadingLevel.CRITICAL) return SeverityLevel.CRITICAL;
        if (level == ReadingLevel.WARNING) return SeverityLevel.WARNING;
        throw new IllegalArgumentException("NORMAL level does not produce alert");
    }
}