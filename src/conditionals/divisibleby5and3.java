package conditionals;
import java.util.Scanner;
public class divisibleby5and3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt();
        if (num % 5 == 0 && num % 3 == 0) {
            System.out.println("Divisible by 5and 3");
        }
        else {
            System.out.println("Divisible is not by 5 and 3");
        }
    }
}
