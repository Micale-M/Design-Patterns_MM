package Banking;

import java.io.PrintStream;

public class BankingFacade {
    private AccountManager accMan = new AccountManager();
    private CreditManager credMan = new CreditManager();
    private LoanManager loanMan = new LoanManager();
    private TransactionManger transMan = new TransactionManger();

    public BankingFacade() {
    }

    protected boolean applyForLoan(String accountNumber, double amount) {
        System.out.println("Processing loan application...");
        if (!this.accMan.hasAccount(accountNumber)) {
            System.out.println("Loan denied, account not found.");
            return false;
        } else {
            int creditScore = this.credMan.getCreditScore("342-34-3462");
            if (creditScore > 200) {
                System.out.println("Loan approved for $" + amount);
                return true;
            } else {
                System.out.println("Loan denied due to credit score.");
                return false;
            }
        }
    }

    protected boolean transferMoney(String from, String to, double amount) {
        System.out.println("Processing transfer...");
        if (!this.accMan.hasAccount(from) && !this.accMan.hasAccount(to)) {
            System.out.println("Transfer failed, one or more invalid accounts.");
            return false;
        } else if (this.accMan.getBalance(from) < amount) {
            System.out.println("Transfer failed, insufficient funds.");
            return false;
        } else {
            this.transMan.transfer(from, to, amount);
            return true;
        }
    }

    protected boolean getAccountSummary(String accountNumber) {
        System.out.println("Getting account summary...");
        if (!this.accMan.hasAccount(accountNumber)) {
            System.out.println("Summary failed, account not found.");
            return false;
        } else {
            System.out.println("Account Number: " + accountNumber);
            PrintStream var10000 = System.out;
            double var10001 = this.accMan.getBalance(accountNumber);
            var10000.println("Balance: $" + var10001);
            if (this.loanMan.hasLoan(accountNumber)) {
                var10000 = System.out;
                var10001 = this.loanMan.getLoanAmount(accountNumber);
                var10000.println("Loan Amount: " + var10001);
            } else {
                System.out.println("No loans active.");
            }

            System.out.println("Credit Score: " + this.credMan.getCreditScore("342-34-3462"));
            return true;
        }
    }
}
