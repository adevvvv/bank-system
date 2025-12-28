public class Customer {
    private static int nextId = 1;
    private final int id;
    private final String fullName;

    public Customer(String fullName) {
        this.id = nextId++;
        this.fullName = fullName;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
}
