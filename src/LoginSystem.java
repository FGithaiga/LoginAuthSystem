import java.util.Scanner;
import java.io.Console;

public class LoginSystem {
    public static void main(String[] args) {
        String correctUsername = "admin";
        String correctPassword = "12345";
        Scanner scanner = new Scanner(System.in);

        int attempts = 0;
        boolean success = false;

        while (attempts < 3) {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = "";

            
            Console console = System.console();
            if (console != null) {
                char[] passwordChars = console.readPassword();
                password = new String(passwordChars);
            } else {
                password = scanner.nextLine(); 
            }

            // Check credentials
            if (username.equals(correctUsername) && password.equals(correctPassword)) {
                System.out.println("Login successful!");
                success = true;
                break;
            } else {
                System.out.println("Invalid credentials. Try again.\n");
                attempts++;
            }
        }

        if (!success) {
            System.out.println("Maximum attempts reached. Access denied.");
        }

        scanner.close();
    }
}