import java.util.ArrayList;

public class Crops extends Zone {
    private ArrayList<Plant> plants;

    public Crops(int code, String zone) {
        this.code = code;
        this.zone = zone;
        this.status = Status.ACTIVE;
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
}