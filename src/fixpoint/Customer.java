package fixpoint;

/** A customer who can log in and book repairs. */
public class Customer {
    private final String username;
    private final String password;
    private final String name;

    public Customer(String username, String password, String name) {
        this.username = username;
        this.password = password;
        this.name = name;
    }

    public String getUsername() { return username; }
    public String getName() { return name; }

    public boolean checkPassword(String input) {
        return password.equals(input);
    }
}