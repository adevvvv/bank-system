public class Main{
    public static void main(String[] args) {

        Transaction deposit = new Transaction(TransactionType.DEPOSIT, 1000, null, "DB1000", true, "OK");
        Transaction failed = new Transaction(TransactionType.WITHDRAW, 5000, "DB1000", null, false, "No funds");

        System.out.println(deposit);
        System.out.println(failed);
    }
}
