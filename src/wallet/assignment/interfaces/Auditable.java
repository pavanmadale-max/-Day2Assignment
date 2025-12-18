package wallet.assignment.interfaces;

public interface Auditable {
    void logAction(String action);
    void track();
}
