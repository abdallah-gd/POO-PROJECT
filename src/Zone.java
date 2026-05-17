//import java.util.ArrayList;
//
//public abstract class Zone {
//
//
//    protected int code;
//    protected String zoneName;
//    protected Status status; // ENUM active or suspended
//    protected GeographicBounds GeographicBounds;
//    protected ArrayList<ProductionRecord> productionRecords = new ArrayList<>();
//
//
//    public Status getStatus(){
//        return status;
//    }
//
//    public void deactivateZone(){
//
//        status = Status.SUSPENDED;
//
//        return ;
//    }
//
//    public void recordProduction(ProductionRecord record) {
//        productionRecords.add(record);
//    }
//
//    public void displayProduction() {
//        if (productionRecords.isEmpty()) {
//            System.out.println("No production records.");
//        } else {
//            for (ProductionRecord r : productionRecords) {
//                System.out.println(r);
//            }
//        }
//    }
//
//
//}

import java.util.ArrayList;

public abstract class Zone {

    protected int code;
    protected String zoneName;
    protected Status status;
    protected GeographicBounds GeographicBounds;
    protected ArrayList<ProductionRecord> productionRecords = new ArrayList<>();

    public Status getStatus() {
        return status;
    }

    // UPDATED - now throws exception if already suspended
    public void deactivateZone() throws ZoneAlreadyInactiveException {
        if (status == Status.SUSPENDED) {
            throw new ZoneAlreadyInactiveException("Zone is already inactive.");
        }
        status = Status.SUSPENDED;
    }

    // ADDED for A2
    public void activateZone() {
        status = Status.ACTIVE;
    }

    public void recordProduction(ProductionRecord record) {
        productionRecords.add(record);
    }

    public void displayProduction() {
        if (productionRecords.isEmpty()) {
            System.out.println("No production records.");
        } else {
            for (ProductionRecord r : productionRecords) {
                System.out.println(r);
            }
        }
    }
}