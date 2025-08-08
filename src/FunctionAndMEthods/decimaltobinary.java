package FunctionAndMethods;  // Fixed typo in package name
import java.util.*;

public class decimaltobinary {
    public static void DecToBin(int n) {
        int pow = 0;
        int binnumb = 0;
        int mynum = n;

        while (n > 0) {
            int rem = n % 2;
            binnumb = binnumb + (rem * (int) Math.pow(10, pow));
            pow++;
            n = n / 2;
        }
        System.out.println("Binary of " + mynum + " = " + binnumb);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int num = sc.nextInt();
        DecToBin(num);
        sc.close();
    }
}
