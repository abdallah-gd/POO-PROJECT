import java.util.ArrayList;

public class Aquaculture extends Zone {
    private ArrayList<AquacultureSpecies> speciesList;

    public Aquaculture(int code, String zone, GeographicBounds bounds) {
        this.code = code;
        this.zoneName = zone;
        this.status = Status.ACTIVE;
        this.GeographicBounds =  bounds;
        this.speciesList = new ArrayList<>();
    }

    // Add a species
    public void addSpecies(AquacultureSpecies species) {
        speciesList.add(species);
    }

    // Remove a species
    public void removeSpecies(AquacultureSpecies species) {
        speciesList.remove(species);
    }

    // Display all species
    public void displaySpecies() {
        for (AquacultureSpecies s : speciesList) {
            System.out.println(s);
        }
    }

    // Get number of species
    public int getSpeciesCount() {
        return speciesList.size();
    }

    @Override
    public String toString() {
        return "Aquaculture{" +
                "code=" + code +
                ", zoneName='" + zoneName + '\'' +
                ", status='" + status + '\'' +
                ", GeographicBounds=" + GeographicBounds +
                '}';
    }
}