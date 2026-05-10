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
    private double minPh;
    private double maxPh;
    private double minMoisture;
    private double maxMoisture;

    Plant(Type family, String plantingDate, String harvestDate, GrowthStage growthStage, double minPh, double maxPh, double minMoisture, double maxMoisture) {
        this.family = family;
        this.plantingDate = plantingDate;
        this.harvestDate = harvestDate;
        this.growthStage = growthStage;
        this.minPh = minPh;
        this.maxPh = maxPh;
        this.minMoisture = minMoisture;
        this.maxMoisture = maxMoisture;
    }
    
    @Override
    public String toString() {
        return "Plant{" +
                "family=" + family +
                ", plantingDate='" + plantingDate + '\'' +
                ", harvestDate='" + harvestDate + '\'' +
                ", growthStage=" + growthStage +
                ", minPh=" + minPh +
                ", maxPh=" + maxPh +
                ", minMoisture=" + minMoisture +
                ", maxMoisture=" + maxMoisture +
                '}';
    }
}
