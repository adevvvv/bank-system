import java.util.*;

public class Bank {
    private final List<Customer> customers = new ArrayList<>();
    private final List<Account> accounts = new ArrayList<>();
    private final List<Transaction> transactions = new ArrayList<>();
    private int nextAccountId = 1000;

    public Customer createCustomer(String fullName) {
        Customer customer = new Customer(fullName);
        customers.add(customer);
        System.out.println("Создан клиент #" + customer.getId());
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
        System.out.println("Открыт дебетовый счет: " + number);
        return account;
    }

    public Account openCreditAccount(Customer owner, double creditLimit) {
        String number = "CR" + nextAccountId++;
        Account account = new CreditAccount(number, owner, creditLimit);
        accounts.add(account);
        System.out.println("Открыт кредитный счет: " + number + " (лимит: " + creditLimit + ")");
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
            transactions.add(new Transaction(TransactionType.DEPOSIT, amount, null, accountNumber, false, "Счет не найден"));
            System.out.println("Пополнение не удалось: счет не найден");
            return false;
        }
        boolean success = account.deposit(amount);
        String message = success ? "УСПЕШНО" : "Неверная сумма (<= 0)";
        transactions.add(new Transaction(TransactionType.DEPOSIT, amount, null, accountNumber, success, message));
        if (success) System.out.println("Пополнено " + amount + " на счет " + accountNumber);
        else System.out.println("Пополнение не удалось: " + message);
        return success;
    }

    public boolean withdraw(String accountNumber, double amount) {
        Account account = findAccount(accountNumber);
        if (account == null) {
            transactions.add(new Transaction(TransactionType.WITHDRAW, amount, accountNumber, null, false, "Счет не найден"));
            System.out.println("Снятие не удалось: счет не найден");
            return false;
        }
        boolean success = account.withdraw(amount);
        String message = success ? "УСПЕШНО" : "Недостаточно средств";
        transactions.add(new Transaction(TransactionType.WITHDRAW, amount, accountNumber, null, success, message));
        if (success) System.out.println("Снято " + amount + " со счета " + accountNumber);
        else System.out.println("Снятие не удалось: " + message);
        return success;
    }

    public boolean transfer(String from, String toStr, double amount) {
        Account fromAccount = findAccount(from);
        Account toAccount = findAccount(toStr);
        if (fromAccount == null || toAccount == null || fromAccount == toAccount) {
            String message = "Неверные счета";
            transactions.add(new Transaction(TransactionType.TRANSFER, amount, from, toStr, false, message));
            System.out.println("Перевод не удался: " + message);
            return false;
        }
        boolean success = fromAccount.transfer(toAccount, amount);
        String message = success ? "УСПЕШНО" : "Перевод не удался";
        transactions.add(new Transaction(TransactionType.TRANSFER, amount, from, toStr, success, message));
        if (success) System.out.println("Переведено " + amount + " с " + from + " на " + toStr);
        else System.out.println("Перевод не удался: " + message);
        return success;
    }

    public void printCustomerAccounts(int customerId) {
        System.out.println("Счета клиента #" + customerId + ":");
        boolean found = false;
        for (Account account : accounts) {
            if (account.getOwner().getId() == customerId) {
                System.out.printf("  %s (%s): %.2f%n", account.getAccountNumber(),
                        account.getTypeName(), account.getBalance());
                found = true;
            }
        }
        if (!found) System.out.println("  Счета не найдены");
    }

    public void printTransactions() {
        System.out.println("История операций:");
        if (transactions.isEmpty()) {
            System.out.println("  Операций нет");
            return;
        }
        for (Transaction transaction : transactions) {
            System.out.println("  " + transaction);
        }
    }

    public void printReport() {
        int debitCount = 0, creditCount = 0;
        double debitBalance = 0, creditBalance = 0;
        int successCount = 0, failedCount = 0;

        for (Account account : accounts) {
            String type = account.getTypeName();
            if (type.equals("Дебетовый")) {
                debitCount++;
                debitBalance += account.getBalanceForReport();
            } else if (type.equals("Кредитный")) {
                creditCount++;
                creditBalance += account.getBalanceForReport();
            }
        }

        for (Transaction transaction : transactions) {
            if (transaction.isSuccess()) successCount++;
            else failedCount++;
        }

        System.out.printf("Дебетовые счета: %d, итого: %.2f%n", debitCount, debitBalance);
        System.out.printf("Кредитные счета: %d, итого: %.2f%n", creditCount, creditBalance);
        System.out.printf("Операций: %d успешных / %d неудачных%n", successCount, failedCount);
    }
}
