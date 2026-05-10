public class AquacultureSpecies {
    public enum HealthStatus {
        HEALTHY, SICK, QUARANTINED
    }

    private int number;
    private String type;
    private int age;
    private int weight;
    private HealthStatus healthStatus;
    private String feedType;
    private int quantityPerMeal;

    AquacultureSpecies(int number, String type, int age, int weight,
                       HealthStatus healthStatus, String feedType, int quantityPerMeal) {
        this.number = number;
        this.type = type;
        this.age = age;
        this.weight = weight;
        this.healthStatus = healthStatus;
        this.feedType = feedType;
        this.quantityPerMeal = quantityPerMeal;
    }

    @Override
    public String toString() {
        return "AquacultureSpecies{" +
                "number=" + number +
                ", type=" + type +
                ", age=" + age +
                ", weight=" + weight +
                ", healthStatus=" + healthStatus +
                ", feedType='" + feedType + '\'' +
                ", quantityPerMeal=" + quantityPerMeal +
                '}';
    }
}