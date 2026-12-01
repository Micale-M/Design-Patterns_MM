package Banking;

public class LoanManager {
    public LoanManager() {
    }

    protected boolean hasLoan(String accountNumber) {
        return accountNumber.equals("34213");
    }

    protected double getLoanAmount(String accountNumber) {
        return (double)1500.0F;
    }
}
