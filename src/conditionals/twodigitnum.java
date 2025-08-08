package conditionals;
import java.util.Scanner;
public class twodigitnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt();
        if (num>9 && num<100) {
            System.out.println("the number is 2 digit number");
        }
        else {
            System.out.println("the number is not 2 digit number");
        }
    }
}
