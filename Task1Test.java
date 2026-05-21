import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class Task1Test {

    @Test
    public void testGetOverdueLoans_WithNullDueDate_ShouldNotThrowException() {

        Task1 service = new Task1();

        LoanAccount account = new LoanAccount();
        account.setDueDate(null);
        account.setOutstandingBalance(1000);

        List<LoanAccount> accounts = new ArrayList<>();
        accounts.add(account);

        List<LoanAccount> result = service.getOverdueLoans(accounts);

        assertNotNull(result);
        assertEquals(0, result.size());
    }

    @Test
    public void testGetOverdueLoans_WithOverdueLoan_ShouldReturnResult() {

        Task1 service = new Task1();

        LoanAccount account = new LoanAccount();
        account.setDueDate(new Date(System.currentTimeMillis() - 86400000));
        account.setOutstandingBalance(5000);

        List<LoanAccount> accounts = new ArrayList<>();
        accounts.add(account);

        List<LoanAccount> result = service.getOverdueLoans(accounts);

        assertEquals(1, result.size());
    }
}
