import java.util.Scanner;
class InvalidLoginException extends Exception {
    InvalidLoginException(String message) {
        super(message);
    }
}
class LoginApplication {
    static void validateLogin(String username, String password)
            throws InvalidLoginException {
        if (!username.equals("admin") || !password.equals("12345")) {
            throw new InvalidLoginException("Invalid username or password.");
        }
        System.out.println("Login successful.");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter username: ");
        String user = sc.nextLine();
        System.out.print("Enter password: ");
        String pass = sc.nextLine();
        try {
            validateLogin(user, pass);
        } catch (InvalidLoginException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
