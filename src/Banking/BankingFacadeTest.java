package Banking;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class BankingFacadeTest {
    BankingFacade bank = new BankingFacade();

    BankingFacadeTest() {
    }

    @Test
    void applyForLoanTestInvalidAcc() {
        Assertions.assertFalse(this.bank.applyForLoan("23", (double)10.0F));
    }

    @Test
    void applyForLoanTestValidAcc() {
        Assertions.assertTrue(this.bank.applyForLoan("34213", (double)10.0F));
    }

    @Test
    void transferMoneyInvalidAcc() {
        Assertions.assertFalse(this.bank.transferMoney("23", "34213", (double)2.0F));
    }

    @Test
    void transferMoneyInsufficientFunds() {
        Assertions.assertFalse(this.bank.transferMoney("34213", "34213", (double)11.0F));
    }

    @Test
    void transferMoneyValid() {
        Assertions.assertTrue(this.bank.transferMoney("34213", "34213", (double)4.0F));
    }

    @Test
    void getAccountSummary() {
        Assertions.assertTrue(this.bank.getAccountSummary("34213"));
    }

    @Test
    void getAccountSummaryInvalid() {
        Assertions.assertFalse(this.bank.getAccountSummary("2"));
    }
}
