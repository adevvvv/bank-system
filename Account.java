public abstract class Account {
    private final String accountNumber;
    private double balance;
    private final Customer owner;

    public Account(String accountNumber, Customer owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = 0.0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    public boolean transfer(Account to, double amount) {
        if (amount <= 0 || to == null) return false;
        if (!this.withdraw(amount)) return false;
        if (!to.deposit(amount)) {
            this.balance += amount;
            return false;
        }
        return true;
    }

    public abstract boolean withdraw(double amount);
    public abstract String getTypeName();
    public abstract double getBalanceForReport();

    public String getAccountNumber() { return accountNumber; }
    public Customer getOwner() { return owner; }
    public double getBalance() { return balance; }
    protected void setBalance(double newBalance) { this.balance = newBalance; }
}
