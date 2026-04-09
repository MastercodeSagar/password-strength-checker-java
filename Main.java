import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--------------------------------");
            System.out.println("Password Strength Checker");
            System.out.println("----------------------------------");
            System.out.print("Enter password: ");
            String password = sc.nextLine();

            checkStrength(password);
        }
    }

    public static void checkStrength(String password) {

        int score = 0;

        // Length check
        if (password.length() >= 8) {
            score++;
        }

        // Uppercase
        if (password.matches(".*[A-Z].*")) {
            score++;
        }

        // Lowercase
        if (password.matches(".*[a-z].*")) {
            score++;
        }

        // Number
        if (password.matches(".*[0-9].*")) {
            score++;
        }

        // Special char
        if (password.matches(".*[@#$%^&+=!].*")) {
            score++;
        }

        // Result
        if (score <= 2) {
            System.out.println("\u001B[31mWeak Password ❌\u001B[0m");
             System.out.println("----------------------------------");
        } else if (score == 3 || score == 4) {
            System.out.println("\u001B[33mMedium Password ⚠️\u001B[0m");
             System.out.println("----------------------------------");
        } else {
            System.out.println("\u001B[32mStrong Password 🔥\u001B[0m");
             System.out.println("----------------------------------");
        }
    }
}