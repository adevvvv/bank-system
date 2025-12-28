import java.util.*;

public class Bank {
    private final List<Customer> customers = new ArrayList<>();
    private final List<Account> accounts = new ArrayList<>();
    private final List<Transaction> transactions = new ArrayList<>();
    private int nextAccountId = 1000;

    public Customer createCustomer(String fullName) {
        Customer customer = new Customer(fullName);
        customers.add(customer);
        System.out.println("Created customer #" + customer.getId() + ": " + customer.getFullName());
        return customer;
    }

    public Customer findCustomer(int id) {
        for (Customer customer : customers) {
            if (customer.getId() == id) return customer;
        }
        return null;
    }

    public Account openDebitAccount(Customer owner) {
        String number = "DB" + nextAccountId++;
        Account account = new DebitAccount(number, owner);
        accounts.add(account);
        System.out.println("Opened debit account: " + number);
        return account;
    }

    public Account openCreditAccount(Customer owner, double creditLimit) {
        String number = "CR" + nextAccountId++;
        Account account = new CreditAccount(number, owner, creditLimit);
        accounts.add(account);
        System.out.println("Opened credit account: " + number + " (limit: " + creditLimit + ")");
        return account;
    }

    public Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) return account;
        }
        return null;
    }

    public boolean deposit(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            transactions.add(new Transaction(TransactionType.DEPOSIT, amount, null, accountNumber, false, "Account not found"));
            System.out.println("Deposit failed: account not found");
            return false;
        }
        boolean success = account.deposit(amount);
        transactions.add(new Transaction(TransactionType.DEPOSIT, amount, null, accountNumber, success, success ? "OK" : "Invalid amount"));
        if (success) System.out.println("Deposited " + amount + " to " + accountNumber);
        return success;
    }

    public boolean withdraw(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            transactions.add(new Transaction(TransactionType.WITHDRAW, amount, accountNumber, null, false, "Account not found"));
            System.out.println("Withdraw failed: account not found");
            return false;
        }
        boolean success = account.withdraw(amount);
        transactions.add(new Transaction(TransactionType.WITHDRAW, amount, accountNumber, null, success, success ? "OK" : "Insufficient funds"));
        if (success) System.out.println("Withdrew " + amount + " from " + accountNumber);
        return success;
    }

    public boolean transfer(String from, String to, double amount) {
        Account fromAccount = findAccount(from);
        Account toAccount = findAccount(to);
        if (fromAccount == null || toAccount == null || fromAccount == toAccount) {
            transactions.add(new Transaction(TransactionType.TRANSFER, amount, from, to, false, "Invalid accounts"));
            System.out.println("Transfer failed: invalid accounts");
            return false;
        }
        boolean success = fromAccount.transfer(toAccount, amount);
        transactions.add(new Transaction(TransactionType.TRANSFER, amount, from, to, success, success ? "OK" : "Transfer failed"));
        if (success) System.out.println("Transferred " + amount + " from " + from + " to " + to);
        return success;
    }

    public void printCustomerAccounts(int customerId) {
        System.out.println("Customer #" + customerId + " accounts:");
        boolean found = false;
        for (Account account : accounts) {
            if (account.getOwner().getId() == customerId) {
                System.out.println("  " + account.getAccountNumber() + ": " + account.getBalance());
                found = true;
            }
        }
        if (!found) System.out.println("  No accounts found");
    }

    public void printTransactions() {
        System.out.println("Transactions:");
        if (transactions.isEmpty()) {
            System.out.println("  No transactions");
            return;
        }
        for (Transaction transaction : transactions) {
            System.out.println("  " + transaction);
        }
    }

    public void printReport() {
        int debitCount = 0, creditCount = 0;
        double debitBalance = 0, creditBalance = 0;
        int successCount = 0;

        for (Account account : accounts) {
            if (account instanceof DebitAccount) {
                debitCount++;
                debitBalance += account.getBalance();
            } else if (account instanceof CreditAccount) {
                creditCount++;
                creditBalance += account.getBalance();
            }
        }

        for (Transaction transaction : transactions) {
            if (transaction.isSuccess()) successCount++;
        }

        System.out.println("Debit accounts: " + debitCount + ", total: " + String.format("%.2f", debitBalance));
        System.out.println("Credit accounts: " + creditCount + ", total: " + String.format("%.2f", creditBalance));
        System.out.println("Successful: " + successCount + "/" + transactions.size());
    }
}
