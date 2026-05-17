//import java.util.ArrayList;
//
//public class LiveStock extends Zone {
//    private ArrayList<Animal> animals;
//    private FeedingProgram feedingProgram; // ADDED
//
//    public LiveStock(int code, String zone, GeographicBounds bounds) {
//        this.code = code;
//        this.zoneName = zone;
//        this.status = Status.ACTIVE;
//        this.GeographicBounds = bounds;
//        this.animals = new ArrayList<>();
//    }
//
//    // Add
//    public void addAnimal(Animal animal) {
//        animals.add(animal);
//    }
//
//    // Remove
//    public void removeAnimal(Animal animal) {
//        animals.remove(animal);
//    }
//
//    // Display all
//    public void displayAnimals() {
//        for (Animal a : animals) {
//            System.out.println(a);
//        }
//    }
//
//    // Get number of
//    public int getAnimalCount() {
//        return animals.size();
//    }
//
//    // ADDED for section 6
//    public void setFeedingProgram(FeedingProgram feedingProgram) {
//        this.feedingProgram = feedingProgram;
//    }
//
//    public void displayFeedingProgram() {
//        if (feedingProgram != null) {
//            System.out.println("Feeding Program: " + feedingProgram);
//        } else {
//            System.out.println("No feeding program set.");
//        }
//    }
//
//    @Override
//    public String toString() {
//        return "LiveStock{" +
//                "code=" + code +
//                ", zoneName='" + zoneName + '\'' +
//                ", status='" + status + '\'' +
//                ", GeographicBounds=" + GeographicBounds +
//                '}';
//    }
//}

import java.util.ArrayList;

public class LiveStock extends Zone {
    private ArrayList<Animal> animals;
    private FeedingProgram feedingProgram;

    public LiveStock(int code, String zone, GeographicBounds bounds) {
        this.code = code;
        this.zoneName = zone;
        this.status = Status.ACTIVE;
        this.GeographicBounds = bounds;
        this.animals = new ArrayList<>();
    }

    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    public void removeAnimal(Animal animal) {
        animals.remove(animal);
    }

    public void displayAnimals() {
        for (Animal a : animals) {
            System.out.println(a);
        }
    }

    public int getAnimalCount() {
        return animals.size();
    }

    public void setFeedingProgram(FeedingProgram feedingProgram) {
        this.feedingProgram = feedingProgram;
    }

    public void displayFeedingProgram() {
        if (feedingProgram != null) {
            System.out.println("Feeding Program: " + feedingProgram);
        } else {
            System.out.println("No feeding program set.");
        }
    }

    // ADDED for A3 - counts SICK and QUARANTINED animals
    public int getSickAnimalCount() {
        int count = 0;
        for (Animal a : animals) {
            if (a.getHealthStatus() == Health.SICK || a.getHealthStatus() == Health.QUARANTINED) {
                count++;
            }
        }
        return count;
    }

    @Override
    public String toString() {
        return "LiveStock{" +
                "code=" + code +
                ", zoneName='" + zoneName + '\'' +
                ", status='" + status + '\'' +
                ", GeographicBounds=" + GeographicBounds +
                '}';
    }
}