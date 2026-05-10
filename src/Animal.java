public class Animal {
    public enum species {
        RUMINANT, POULTRY
    }
    public enum health {
        HEALTHY, SICK, QUARANTINED
    }
    private int number;
    private species specie;
    private int age;
    private int weight;
    private health healthStatus;
    private double longitude;
    private double latitude;
    private String feedType;
    private int quantityPerMeal;

    Animal(int number, species specie, int age, int weight, health healthStatus, double longitude, double latitude, String feedType, int quantityPerMeal) {
        this.number = number;
        this.specie = specie;
        this.age = age;
        this.weight = weight;
        this.healthStatus = healthStatus;
        this.longitude = longitude;
        this.latitude = latitude;
        this.feedType = feedType;
        this.quantityPerMeal = quantityPerMeal;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "number=" + number +
                ", specie=" + specie +
                ", age=" + age +
                ", weight=" + weight +
                ", healthStatus=" + healthStatus +
                ", longitude=" + longitude +
                ", latitude=" + latitude +
                ", feedType='" + feedType + '\'' +
                ", quantityPerMeal=" + quantityPerMeal +
                '}';
    }

}
