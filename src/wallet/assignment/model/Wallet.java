package wallet.assignment.model;



import wallet.assignment.interfaces.Auditable;
import wallet.assignment.interfaces.Transactable;


public class Wallet extends BaseEntity implements Transactable, Auditable {


    private double balance;


    public Wallet(Long id, double balance) {
        super(id);
        this.balance = balance;
    }


    @Override
    public void credit(double amount) {
        balance += amount;
        logAction("Credited: " + amount);
    }


    @Override
    public void debit(double amount) {
        balance -= amount;
        logAction("Debited: " + amount);
    }


    @Override
    public void transfer(Transactable target, double amount) {
        debit(amount);
        target.credit(amount);
        logAction("Transferred: " + amount);
    }


    @Override
    public void logAction(String action) {
        System.out.println("[LOG] " + action);
    }


    @Override
    public void track() {
        System.out.println("Tracking wallet activity");
    }
}
