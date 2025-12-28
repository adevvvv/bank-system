public class CreditAccount extends Account {
    private final double creditLimit;

    public CreditAccount(String accountNumber, Customer owner, double creditLimit) {
        super(accountNumber, owner);
        this.creditLimit = creditLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() - amount < -creditLimit) return false;
        setBalance(getBalance() - amount);
        return true;
    }
}
