package alerts;

import enums.AlertStatus;
import enums.SeverityLevel;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AlertHistory {
    private static AlertHistory instance;
    private List<Alert> alerts;

    private AlertHistory() {
        alerts = new ArrayList<>();
    }

    public static AlertHistory getInstance() {
        if (instance == null) {
            instance = new AlertHistory();
        }
        return instance;
    }

    // Add a new alert
    public void addAlert(Alert alert) {
        alerts.add(alert);
    }

    // Get all alerts
    public List<Alert> getAllAlerts() {
        return new ArrayList<>(alerts);
    }

    // Get alerts by sensor ID
    public List<Alert> getAlertsBySensor(String sensorId) {
        return alerts.stream()
                .filter(a -> a.getSensorId().equals(sensorId))
                .collect(Collectors.toList());
    }

    // Get alerts by severity (WARNING, CRITICAL)
    public List<Alert> getAlertsBySeverity(SeverityLevel severity) {
        return alerts.stream()
                .filter(a -> a.getSeverity() == severity)
                .collect(Collectors.toList());
    }

    // Get alerts by status (ACTIVE, ACKNOWLEDGED, DISMISSED)
    public List<Alert> getAlertsByStatus(AlertStatus status) {
        return alerts.stream()
                .filter(a -> a.getStatus() == status)
                .collect(Collectors.toList());
    }

    // Get active alerts (not acknowledged or dismissed)
    public List<Alert> getActiveAlerts() {
        return alerts.stream()
                .filter(a -> a.getStatus() == AlertStatus.ACTIVE)
                .collect(Collectors.toList());
    }

    // Get alerts after a given timestamp
    public List<Alert> getAlertsAfter(LocalDateTime dateTime) {
        return alerts.stream()
                .filter(a -> a.getTimestamp().isAfter(dateTime))
                .collect(Collectors.toList());
    }

    // Acknowledge an alert by ID
    public boolean acknowledgeAlert(String alertId) {
        for (Alert a : alerts) {
            if (a.getId().equals(alertId) && a.getStatus() == AlertStatus.ACTIVE) {
                a.acknowledge();
                return true;
            }
        }
        return false;
    }

    // Dismiss an alert by ID (only if acknowledged or active)
    public boolean dismissAlert(String alertId) {
        for (Alert a : alerts) {
            if (a.getId().equals(alertId) && a.getStatus() != AlertStatus.DISMISSED) {
                a.dismiss();
                return true;
            }
        }
        return false;
    }

    // Clear all alerts (for testing or reset)
    public void clearAll() {
        alerts.clear();
    }
}