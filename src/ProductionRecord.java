import java.time.LocalDate;

public class ProductionRecord {
    private LocalDate date;
    private ProductionType type;
    private double value;
    private String unit;

    public ProductionRecord(LocalDate date, ProductionType type, double value, String unit) {
        this.date = date;
        this.type = type;
        this.value = value;
        this.unit = unit;
    }

    @Override
    public String toString() {
        return "ProductionRecord{" +
                "date=" + date +
                ", type=" + type +
                ", value=" + value +
                ", unit='" + unit + '\'' +
                '}';
    }
}