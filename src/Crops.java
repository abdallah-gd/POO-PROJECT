import java.util.ArrayList;

public class Crops extends Zone {
    private ArrayList<Plant> plants;

    public Crops(int code, String zone, GeographicBounds bounds) {
        this.code = code;
        this.zoneName = zone;
        this.status = Status.ACTIVE;
        this.GeographicBounds = bounds;
        this.plants = new ArrayList<>();
    }

    // Add a plant
    public void addPlant(Plant plant) {
        plants.add(plant);
    }

    // Remove a plant
    public void removePlant(Plant plant) {
        plants.remove(plant);
    }

    // Display all plants
    public void displayPlants() {
        for (Plant p : plants) {
            System.out.println(p);
        }
    }

    // Get number of plants
    public int getPlantCount() {
        return plants.size();
    }

    @Override
    public String toString() {
        return "Crop{" +
                "code=" + code +
                ", zoneName='" + zoneName + '\'' +
                ", status='" + status + '\'' +
                ", GeographicBounds=" + GeographicBounds +
                '}';
    }
}