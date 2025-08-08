import java.util.Scanner;

public class Atm {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        float balance = 1000;

        System.out.println("Welcome to the ATM");
        System.out.println("Enter 1 to check balance");
        System.out.println("Enter 2 to withdraw money");
        System.out.println("Enter 3 to deposit money");

        choice = scanner.nextInt();

        switch (choice) {
            case 1:
                checkBalance(balance);
                break;
            case 2:
                balance = withdraw(balance, scanner);
                break;
            case 3:
                balance = deposit(balance, scanner);
                break;
            default:
                System.out.println("Invalid choice!");
                break;
        }
        scanner.close();
    }

    public static void checkBalance(float balance) {
        System.out.println("Your current balance is: " + balance);
    }

    public static float withdraw(float balance, Scanner scanner) {
        System.out.println("Enter the amount you want to withdraw:");
        float amount = scanner.nextFloat();

        if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Successfully withdrawn: " + amount);
            checkBalance(balance);
        }
        return balance;
    }

    public static float deposit(float balance, Scanner scanner) {
        System.out.println("Enter the amount you want to deposit:");
        float amount = scanner.nextFloat();

        balance += amount;
        System.out.println("Successfully deposited: " + amount);
        checkBalance(balance);

        return balance;
    }
}