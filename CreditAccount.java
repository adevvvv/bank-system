public class CreditAccount extends Account {
    private final double creditLimit;

    public CreditAccount(String accountNumber, Customer owner, double creditLimit) {
        super(accountNumber, owner);
        this.creditLimit = creditLimit > 0 ? creditLimit : 10000.0;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) return false;
        double currentBalance = getBalance();
        if (currentBalance - amount < -creditLimit) return false;
        setBalance(currentBalance - amount);
        return true;
    }

    @Override
    public String getTypeName() { return "Кредитный"; }
    @Override
    public double getBalanceForReport() { return getBalance(); }
}
