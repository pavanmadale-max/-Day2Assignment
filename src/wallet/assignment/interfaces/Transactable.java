package wallet.assignment.interfaces;



public interface Transactable {
    void credit(double amount);
    void debit(double amount);
    void transfer(Transactable target, double amount);
}
