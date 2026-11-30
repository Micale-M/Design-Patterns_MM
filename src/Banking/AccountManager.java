package Banking;

public class AccountManager {
    public AccountManager() {
    }

    protected boolean hasAccount(String accountNumber) {
        return accountNumber.equals("34213");
    }

    protected double getBalance(String accountNumber) {
        return this.hasAccount(accountNumber) ? (double)10.0F : (double)0.0F;
    }
}
