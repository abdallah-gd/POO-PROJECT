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
    private int longitude;
    private int latitude;
    private String feedType;
    private int quantityPerMeal;

}
