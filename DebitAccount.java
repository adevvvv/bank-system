public class DebitAccount extends Account {
    public DebitAccount(String accountNumber, Customer owner) {
        super(accountNumber, owner);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() < amount) return false;
        setBalance(getBalance() - amount);
        return true;
    }
}
