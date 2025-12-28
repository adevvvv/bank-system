public class Main {
    public static void main(String[] args) {
        Customer owner = new Customer("Тестовый клиент");

        DebitAccount debit = new DebitAccount("DB1000", owner);
        CreditAccount credit = new CreditAccount("CR1001", owner, 10000);

        System.out.println("Debit deposit: " + debit.deposit(500));
        System.out.println("Debit balance: " + debit.getBalance());
        System.out.println("Debit withdraw OK: " + debit.withdraw(200));
        System.out.println("Debit withdraw FAIL: " + debit.withdraw(400));
        System.out.println("Debit final balance: " + debit.getBalance());

        System.out.println("\nCredit deposit: " + credit.deposit(1000));
        System.out.println("Credit withdraw over limit: " + credit.withdraw(12000));
        System.out.println("Credit balance: " + credit.getBalance());
    }
}
