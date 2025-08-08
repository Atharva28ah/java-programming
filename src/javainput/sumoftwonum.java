package javainput;
import java.util.Scanner;
public class sumoftwonum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an X1: ");
        int X1 = sc.nextInt();
        System.out.println("Enter an X2: ");
        int X2= sc.nextInt();
        int sum = X1 + X2;
        System.out.println("the sum is="+sum);
    }
}
