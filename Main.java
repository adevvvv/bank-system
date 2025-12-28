public class Main {
    public static void main(String[] args) {

        Customer c1 = new Customer("Иван Иванов");
        Customer c2 = new Customer("Петр Петров");

        System.out.println(c1.getFullName() + " ID: " + c1.getId());
        System.out.println(c2.getFullName() + " ID: " + c2.getId());
    }
}
