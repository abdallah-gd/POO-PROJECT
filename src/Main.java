

public class Main{
    public static void main(String[]args){
    ThresholdRange tempRange = new ThresholdRange(15.0,35.0);
    ThresholdRange phRange = new ThresholdRange(6.0,7.5);
    ThresholdRange humRange = new ThresholdRange(40.0,80.0);
    ThresholdRange oxyRange = new ThresholdRange(5.0,12.0);
    System.out.println("Temp range  : " +tempRange);


    EnvironmentalSensor tempSensor = new EnvironmentalSensor(
    "S001","Z001");

    SoilSensor phSensor  = new SoilSensor(
        "S002","Z001");

    WaterSensor oxySensor = new WaterSensor(
        "S002","Z003");

    BiometricSensor bioSensor = new BiometricSensor (
        "S004", "Z002" );

    GPSSensor gpsSensor = new GPSSensor ("S005","Z002");
    System.out.println("tempSensor : " +tempSensor);


        }
}