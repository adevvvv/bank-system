import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        System.out.println("Добро пожаловать в Банк МГТУ!");

        do {
            printMenu();
            System.out.print("Выбор (1-10): ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());

                switch (choice) {
                    case 1 -> {
                        System.out.print("ФИО клиента: ");
                        bank.createCustomer(scanner.nextLine().trim());
                    }
                    case 2 -> {
                        System.out.print("ID клиента: ");
                        int custId = Integer.parseInt(scanner.nextLine().trim());
                        Customer customer = bank.findCustomer(custId);
                        if (customer != null) {
                            bank.openDebitAccount(customer);
                        } else {
                            System.out.println("Клиент не найден");
                        }
                    }
                    case 3 -> {
                        System.out.print("ID клиента: ");
                        int custId3 = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Кредитный лимит: ");
                        double limit = Double.parseDouble(scanner.nextLine().trim());
                        Customer creditCustomer = bank.findCustomer(custId3);
                        if (creditCustomer != null) {
                            bank.openCreditAccount(creditCustomer, limit);
                        } else {
                            System.out.println("Клиент не найден");
                        }
                    }
                    case 4 -> {
                        System.out.print("Номер счета: ");
                        String accountNumber = scanner.nextLine().trim();
                        System.out.print("Сумма: ");
                        double amount = Double.parseDouble(scanner.nextLine().trim());
                        bank.deposit(accountNumber, amount);
                    }
                    case 5 -> {
                        System.out.print("Номер счета: ");
                        String withdrawAccount = scanner.nextLine().trim();
                        System.out.print("Сумма: ");
                        double amount5 = Double.parseDouble(scanner.nextLine().trim());
                        bank.withdraw(withdrawAccount, amount5);
                    }
                    case 6 -> {
                        System.out.print("Со счета: ");
                        String fromAccount = scanner.nextLine().trim();
                        System.out.print("На счет: ");
                        String toAccount = scanner.nextLine().trim();
                        System.out.print("Сумма: ");
                        double amount6 = Double.parseDouble(scanner.nextLine().trim());
                        bank.transfer(fromAccount, toAccount, amount6);
                    }
                    case 7 -> {
                        System.out.print("ID клиента: ");
                        int custId7 = Integer.parseInt(scanner.nextLine().trim());
                        bank.printCustomerAccounts(custId7);
                    }
                    case 8 -> bank.printTransactions();
                    case 9 -> bank.printReport();
                    case 10 -> {
                        System.out.println("Спасибо за использование Банка МГТУ!");
                        break;
                    }
                    default -> System.out.println("Выберите число от 1 до 10");
                }
            } catch (NumberFormatException e) {
                System.out.println("Неверный ввод! Используйте числа.");
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

        } while (choice != 10);

        scanner.close();
    }

    static void printMenu() {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("БАНК МГТУ");
        System.out.println("═".repeat(50));
        System.out.println("1. Создать клиента");
        System.out.println("2. Открыть дебетовый счет");
        System.out.println("3. Открыть кредитный счет");
        System.out.println("4. Пополнить");
        System.out.println("5. Снять");
        System.out.println("6. Перевести");
        System.out.println("7. Счета клиента");
        System.out.println("8. Транзакции");
        System.out.println("9. Отчет банка");
        System.out.println("10. Выход");
        System.out.println("═".repeat(50));
    }
}
