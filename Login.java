package inventory;

import java.util.Scanner;

public class Login {

    // Fixed username and password
    private String correctUsername = "admin";
    private String correctPassword = "admin123";
    private int maxAttempts = 3;      // Maximum wrong attempts allowed

    public boolean login() {

        Scanner sc = new Scanner(System.in);
        int attempts = 0;

        System.out.println("==========================================");
        System.out.println("    INVENTORY MANAGEMENT SYSTEM - LOGIN   ");
        System.out.println("==========================================");

        // Keep asking until max attempts reached
        while (attempts < maxAttempts) {

            System.out.print("\nEnter Username : ");
            String username = sc.next();

            System.out.print("Enter Password : ");
            String password = sc.next();

            // Check username and password
            if (username.equals(correctUsername) && password.equals(correctPassword)) {
                System.out.println("\n✅ Login Successful! Welcome Admin!");
                System.out.println("==========================================");
                return true;       // Login success

            } else {
                attempts++;
                int remaining = maxAttempts - attempts;

                if (remaining > 0) {
                    System.out.println("❌ Wrong Username or Password!");
                    System.out.println("⚠️  Attempts Remaining: " + remaining);
                } else {
                    System.out.println("\n🔒 Account Locked! Too many wrong attempts!");
                    System.out.println("Please contact administrator.");
                }
            }
        }
        return false;      // Login failed
    }
}