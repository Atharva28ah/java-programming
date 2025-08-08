package FunctionAndMethods;
import java.util.*;

public class prime {
    // Function to check if a number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) return false; // 0 and 1 are not prime
        if (n == 2) return true;  // 2 is the only even prime

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false; // If divisible, not a prime
            }
        }
        return true; // If no divisors found, it's prime
    }

    // Function to print all prime numbers in range 2 to n
    public static void Primeinrange(int n) {
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {  // Removed incorrect semicolon
                System.out.print(i + " "); // Print prime number
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Primeinrange(10); // Testing with range 10
    }
}
