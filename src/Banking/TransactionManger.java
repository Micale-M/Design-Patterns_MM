package Banking;

public class TransactionManger {
    public TransactionManger() {
    }

    protected void transfer(String from, String to, double amount) {
        System.out.println("Transferred $" + amount + " from " + from + "to " + to + ".");
    }
}