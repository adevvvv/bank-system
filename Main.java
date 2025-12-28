import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("Welcome to BMSTU Bank!");

        do {
            printMenu();
            System.out.print("Choice (1-10): ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Customer name: ");
                        bank.createCustomer(scanner.nextLine());
                    }
                    case 2 -> {
                        System.out.print("Customer ID: ");
                        Customer customer = bank.findCustomer(scanner.nextInt());
                        scanner.nextLine();
                        if (customer != null) {
                            bank.openDebitAccount(customer);
                        } else {
                            System.out.println("Customer not found");
                        }
                    }
                    case 3 -> {
                        System.out.print("Customer ID: ");
                        int customerId = scanner.nextInt();
                        System.out.print("Credit limit: ");
                        double limit = scanner.nextDouble();
                        scanner.nextLine();
                        Customer creditCustomer = bank.findCustomer(customerId);
                        if (creditCustomer != null) {
                            bank.openCreditAccount(creditCustomer, limit);
                        } else {
                            System.out.println("Customer not found");
                        }
                    }
                    case 4 -> {
                        System.out.print("Account number: ");
                        String accountNumber = scanner.nextLine();
                        System.out.print("Amount: ");
                        bank.deposit(accountNumber, scanner.nextDouble());
                        scanner.nextLine();
                    }
                    case 5 -> {
                        System.out.print("Account number: ");
                        String withdrawAccount = scanner.nextLine();
                        System.out.print("Amount: ");
                        bank.withdraw(withdrawAccount, scanner.nextDouble());
                        scanner.nextLine();
                    }
                    case 6 -> {
                        System.out.print("From account: ");
                        String fromAccount = scanner.nextLine();
                        System.out.print("To account: ");
                        String toAccount = scanner.nextLine();
                        System.out.print("Amount: ");
                        bank.transfer(fromAccount, toAccount, scanner.nextDouble());
                        scanner.nextLine();
                    }
                    case 7 -> {
                        System.out.print("Customer ID: ");
                        bank.printCustomerAccounts(scanner.nextInt());
                        scanner.nextLine();
                    }
                    case 8 -> bank.printTransactions();
                    case 9 -> bank.printReport();
                    case 10 -> System.out.println("Thank you for using BMSTU Bank!");
                    default -> System.out.println("Please select a number from 1 to 10");
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please use numbers.");
                scanner.nextLine();
                choice = 0;
            }

        } while (choice != 10);

        scanner.close();
    }

    static void printMenu() {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("BMSTU BANK");
        System.out.println("═".repeat(50));
        System.out.println("1. Create customer");
        System.out.println("2. Open debit account");
        System.out.println("3. Open credit account");
        System.out.println("4. Deposit");
        System.out.println("5. Withdraw");
        System.out.println("6. Transfer");
        System.out.println("7. Customer accounts");
        System.out.println("8. Transactions");
        System.out.println("9. Bank report");
        System.out.println("10. Exit");
        System.out.println("═".repeat(50));
    }
}
