import com.bank.exception.InsufficientFundsException;
import com.bank.model.Account;
import com.bank.model.CurrentAccount;
import com.bank.model.SavingsAccount;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// From the project root:
// javac -d out -sourcepath src tests/WithdrawalLimitsTest.java
// java -cp out WithdrawalLimitsTest
public class WithdrawalLimitsTest {
    public static void main(String[] args) throws InsufficientFundsException {
        LocalDateTime opened = LocalDateTime.of(2026, 1, 1, 0, 0);
        Account savings = new SavingsAccount(100001, 1, "test", new BigDecimal("1500.00"), opened);
        Account current = new CurrentAccount(100002, 2, "test", new BigDecimal("-9500.00"), opened);

        // Withdrawing Rs. 500 leaves exactly Rs. 1000 or reaches the Rs. 10000 overdraft.
        checkLimit(savings);
        checkLimit(current);
    }

    private static void checkLimit(Account account) throws InsufficientFundsException {
        account.validateWithdrawal(new BigDecimal("500.00"));
        try {
            account.validateWithdrawal(new BigDecimal("500.01"));
        } catch (InsufficientFundsException expected) {
            return;
        }
        throw new AssertionError(account.getAccountType() + " allowed one paisa beyond the limit");
    }
}
