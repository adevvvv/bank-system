public class Main{
    public static void main(String[] args) {
        Bank bank = new Bank();

        // 1. Создание клиентов
        Customer c1 = bank.createCustomer("Иван Иванов");
        Customer c2 = bank.createCustomer("Петр Петров");

        // 2. Открытие счетов
        bank.openDebitAccount(c1);
        bank.openCreditAccount(c2, 5000);

        // 3. Операции
        bank.deposit("DB1000", 1000);
        bank.withdraw("DB1000", 300);
        bank.deposit("CR1001", 2000);

        // 4. Отчеты
        System.out.println("\n=== Customer #1 Accounts ===");
        bank.printCustomerAccounts(c1.getId());

        System.out.println("\n=== All Transactions ===");
        bank.printTransactions();

        System.out.println("\n=== Bank Report ===");
        bank.printReport();
    }
}
