import java.util.ArrayList;

public class LiveStock extends Zone {
    private ArrayList<Animal> animals;

    public LiveStock(int code, String zone) {
        this.code = code;
        this.zone = zone;
        this.status = Status.ACTIVE;
        this.animals = new ArrayList<>();
    }

    // Add an animal
    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    // Remove an animal
    public void removeAnimal(Animal animal) {
        animals.remove(animal);
    }

    // Display all animals
    public void displayAnimals() {
        for (Animal a : animals) {
            System.out.println(a);
        }
    }

    // Get number of animals
    public int getAnimalCount() {
        return animals.size();
    }
}