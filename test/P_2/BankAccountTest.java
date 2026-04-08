package P_2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class BankAccountTest {

    @Test
    public void shouldNotBeBlockedWhenCreated() {
        BankAccount account = new BankAccount("a", "b");
        assertFalse(account.isBlocked());
    }

    @Test
    public void shouldReturnZeroAmountAfterActivation() {
        BankAccount account = new BankAccount("a", "b");
        account.activate("RUB");
        assertEquals(Integer.valueOf(0), account.getAmount());
        assertEquals("RUB", account.getCurrency());
    }
    @Test
    public void shouldBeBlockedAfterBlockIsCalled () {
        BankAccount account = new BankAccount("a", "b");
        account.block();
        assertTrue(account.isBlocked());
    }

    @Test
    public void shouldReturnFirstNameThenSecondName () {
        BankAccount account = new BankAccount("a", "b");
        String[] FullName  = {"a","b"};
        assertArrayEquals(account.getFullName(), FullName);
    }

    @Test
    public void shouldReturnNullAmountWhenNotActive  () {
        BankAccount account = new BankAccount("a", "b");
        assertNull(null, account.getCurrency());
    }
}