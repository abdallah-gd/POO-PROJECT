public abstract class Zone {

    public enum Status {
        ACTIVE, SUSPENDED
    }

    protected int code;
    protected String zone;
    protected Status status; // ENUM active or suspended
    protected int threshHoldMin;
    protected int threshHoldMax;
}
