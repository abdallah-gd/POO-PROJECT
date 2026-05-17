import java.util.ArrayList;


public class Main {
    public static void main(String[] args) {


        // 1. FARM CREATION
        System.out.println("---1. Farm Creation ---");
        Farm farm = new Farm("F001","Green Valley Farm");
        System.out.println("Farm Created: "+farm);
        // 2. ZONE CREATION
        System.out.println("\n---2. Zone Creation ---");
        GeographicBounds bounds1 = new GeographicBounds(36.5,3.0,36.8,3.5);
        GeographicBounds bounds2 = new GeographicBounds(36.6,3.1,36.9,3.6);
        GeographicBounds bounds3 = new GeographicBounds(36.4,2.9,36.7,3.3);
        Crops cropZone = new Crops(1954,"tershi",bounds1);
        LiveStock liveStockZone = new LiveStock(1963,"pulayi",bounds2);
        Aquaculture aquacultureZone = new Aquaculture(2019,"serdine",bounds3);
        farm.addZone(cropZone);
        farm.addZone(liveStockZone);
        farm.addZone(aquacultureZone);

        //3. ZONE OVERVIEW
        System.out.println("\n--- 3.Zone overview ---");
        farm.displayZone();

        // 4. CROP MANAGEMENT
        System.out.println("\n--- 4.Crop management ---");
        Plant wheat = new Plant(Type.CEREAL,"05/10/2025","05/12/2025", GrowthStage.MATURE,6.0,7.5,40.0,70.0);
        Plant tomato = new Plant(Type.VEGETABLE,"05/10/2025","05/12/2025",GrowthStage.MATURE,5.5,7.0,41.0,71.0);
        cropZone.addPlant(wheat);
        cropZone.addPlant(tomato);
        System.out.println("\nGrowth stage wheat: " + wheat.getGrowthStage());

        // 5. ANIMAL MANAGEMENT
        System.out.println("\n--- 5. Animal management ---");
        Animal cow1 = new Animal(1232,Species.RUMINANT,6, 170, Health.HEALTHY,12.43,34.65,"Hay",15);
        Animal cow2 = new Animal(1233,Species.RUMINANT,4, 180, Health.QUARANTINED,15.43,32.65,"Hay",15);
        Animal sheep1 = new Animal(1234,Species.RUMINANT,6, 120, Health.SICK,16.43,36.65,"Hay",15);

        liveStockZone.addAnimal(cow1);
        liveStockZone.addAnimal(cow2);
        liveStockZone.addAnimal(sheep1);
        System.out.println("Animal: " + cow1);

        // 5. FEEDING PROGRAM
        System.out.println("\n--- 5. feeding program ---");

        FeedingProgram feedProg = new FeedingProgram("Hay", 15.0);
        liveStockZone.setFeedingProgram(feedProg);
        liveStockZone.displayFeedingProgram();

        // 7. ZONE SUSPENSION
        System.out.println("\n --- 7. Zone Suspension ---");
        
        System.out.println("Status Before: " + liveStockZone.getStatus());
        try {
            liveStockZone.deactivateZone();
        } catch (ZoneAlreadyInactiveException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Status after: " + liveStockZone.getStatus());

        System.out.println("\n--- 8. Production Record ---");
        ProductionRecord milkRecord = new ProductionRecord(
                java.time.LocalDate.now(), ProductionType.MILK_YIELD, 120.5, "liters");
        liveStockZone.recordProduction(milkRecord);
        liveStockZone.displayProduction();

        // 9. FINAL OVERVIEW
        System.out.println("\n--- 9. Final Overview ---");
        farm.displayAllZones();

        // 10. EVAL MODIFICATION
        // A1
        System.out.println("\n--- 10. [EVAL MOD A1] ---");
        System.out.println("cow1 isHealthy(500.0) → " + cow1.isHealthy(500.0));
        System.out.println("cow1 isHealthy(600.0) → " + cow1.isHealthy(600.0));
        System.out.println("sheep1 isHealthy(50.0) → " + sheep1.isHealthy(50.0));

        // A2
        System.out.println("\n[EVAL MOD A2] :");
        try {
            aquacultureZone.deactivateZone();
            System.out.println("desactivate Zone");
        } catch (ZoneAlreadyInactiveException e) {
            System.out.println("OK - ZoneAlreadyInactiveException caught : " + e.getMessage());
        }
        aquacultureZone.activateZone();
        System.out.println("Reactivated : " + aquacultureZone.getStatus());

        // A3
        System.out.println("\n--- [EVAL MOD A3] ---");
        System.out.println("Sick/quarantined count : " + liveStockZone.getSickAnimalCount());
        sheep1.setHealthStatus(Health.QUARANTINED);
        System.out.println("After quarantine - count : " + liveStockZone.getSickAnimalCount());
        cow1.setHealthStatus(Health.SICK);
        System.out.println("After cow1 sick - count : " + liveStockZone.getSickAnimalCount());
    }
}