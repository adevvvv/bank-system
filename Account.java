public abstract class Account {
    private final String accountNumber;
    private double balance;
    private final Customer owner;

    protected Account(String accountNumber, Customer owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = 0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    public abstract boolean withdraw(double amount);

    public boolean transfer(Account to, double amount) {
        if (amount <= 0 || to == null) return false;
        if (!withdraw(amount)) return false;
        if (!to.deposit(amount)) {
            balance += amount;
            return false;
        }
        return true;
    }

    public double getBalance() { return balance; }
    public final void setBalance(double newBalance) {
        this.balance = newBalance;
    }
    public String getAccountNumber() { return accountNumber; }
    public Customer getOwner() { return owner; }
}
