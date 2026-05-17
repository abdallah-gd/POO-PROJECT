//public class Animal {
//
//    private int number;
//    private Species specie;
//    private int age;
//    private int weight;
//    private Health healthStatus;
//    private double longitude;
//    private double latitude;
//    private String feedType;
//    private int quantityPerMeal;
//
//    Animal(int number, Species specie, int age, int weight, Health healthStatus, double longitude, double latitude, String feedType, int quantityPerMeal) {
//        this.number = number;
//        this.specie = specie;
//        this.age = age;
//        this.weight = weight;
//        this.healthStatus = healthStatus;
//        this.longitude = longitude;
//        this.latitude = latitude;
//        this.feedType = feedType;
//        this.quantityPerMeal = quantityPerMeal;
//    }
//
//    @Override
//    public String toString() {
//        return "Animal{" +
//                "number=" + number +
//                ", specie=" + specie +
//                ", age=" + age +
//                ", weight=" + weight +
//                ", healthStatus=" + healthStatus +
//                ", longitude=" + longitude +
//                ", latitude=" + latitude +
//                ", feedType='" + feedType + '\'' +
//                ", quantityPerMeal=" + quantityPerMeal +
//                '}';
//    }
//
//}

public class Animal {

    private int number;
    private Species specie;
    private int age;
    private double weight; // changed to double
    private Health healthStatus;
    private double longitude;
    private double latitude;
    private String feedType;
    private int quantityPerMeal;

    Animal(int number, Species specie, int age, double weight, Health healthStatus,
           double longitude, double latitude, String feedType, int quantityPerMeal) {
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

    // ADDED for A1 - checks if animal weight is above threshold
    public boolean isHealthy(double weightThreshold) {
        return weight >= weightThreshold;
    }

    // ADDED for A3
    public double getWeight() {
        return weight;
    }

    // ADDED for A3
    public void setHealthStatus(Health healthStatus) {
        this.healthStatus = healthStatus;
    }

    public Health getHealthStatus() {
        return healthStatus;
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
