import java.util.ArrayList;

public class Aquaculture extends Zone {
    private ArrayList<AquacultureSpecies> speciesList;

    public Aquaculture(int code, String zone) {
        this.code = code;
        this.zone = zone;
        this.status = Status.ACTIVE;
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
}