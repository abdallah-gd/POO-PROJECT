//import java.util.ArrayList;
//
//public class Farm {
//    private String code ;
//    private String farmName;
//    private ArrayList<Zone> zones;
//
//    public Farm(String code, String farmName) {
//        this.code = code;
//        this.farmName = farmName;
//        this.zones = new ArrayList<>();
//    }
//
//    // Add a zone
//    public void addZone(Zone zone) {
//        zones.add(zone);
//    }
//
//    // Remove a zone
//    public void removeZone(Zone zone) {
//        zones.remove(zone);
//    }
//
//    // Display all  zones
//    public void displayZone() {
//        for (Zone z : zones) {
//            System.out.println(z);
//        }
//    }
//
//    @Override
//    public String toString() {
//        return "Farm{" +
//                "code=" + code +
//                ", farmName=" + farmName +
//                '}';
//    }
//
//}

import java.util.ArrayList;

public class Farm {
    private String code;
    private String farmName;
    private ArrayList<Zone> zones;

    public Farm(String code, String farmName) {
        this.code = code;
        this.farmName = farmName;
        this.zones = new ArrayList<>();
    }

    public void addZone(Zone zone) {
        zones.add(zone);
    }

    public void removeZone(Zone zone) {
        zones.remove(zone);
    }

    public void displayZone() {
        for (Zone z : zones) {
            System.out.println(z);
        }
    }

    // ADDED for section 9
    public void displayAllZones() {
        System.out.println("Farm: " + farmName + " | Total zones: " + zones.size());
        for (Zone z : zones) {
            System.out.println(z);
        }
    }

    @Override
    public String toString() {
        return "Farm{" +
                "code=" + code +
                ", farmName=" + farmName +
                '}';
    }
}