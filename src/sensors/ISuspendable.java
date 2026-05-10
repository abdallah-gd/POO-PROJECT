package sensors;   

public interface ISuspendable {
    void suspend();
    void reactivate();
    boolean isActive();
}