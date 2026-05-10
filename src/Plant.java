public class Plant{
    public enum Type {
        CEREAL, FRUIT, VEGETABLE
    }

    public enum GrowthStage {
        SEEDLING, VEGETATIVE, FLOWERING, MATURE, HARVEST
    }

    private Type family;
    private String plantingDate;
    private String harvestDate;
    private GrowthStage growthStage;
    private int minPh;
    private int maxPh;
    private int minMoisture;
    private int maxMoisture;

    Plant(Type family, String plantingDate, String harvestDate, GrowthStage growthStage, int minPh, int maxPh, int minMoisture, int maxMoisture) {
        this.family = family;
        this.plantingDate = plantingDate;
        this.harvestDate = harvestDate;
        this.growthStage = growthStage;
        this.minPh = minPh;
        this.maxPh = maxPh;
        this.minMoisture = minMoisture;
        this.maxMoisture = maxMoisture;
    }
}
