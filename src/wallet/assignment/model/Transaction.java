package wallet.assignment.model;



public class Transaction {
    private String reference;
    private double amount;


    public Transaction(String reference, double amount) {
        this.reference = reference;
        this.amount = amount;
    }
}
