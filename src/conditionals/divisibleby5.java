package conditionals;
import java.util.Scanner;
public class divisibleby5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt();
        if (num % 5 == 0) {
            System.out.println("the number "+num+" Divisible by 5");
        }
        else{
            System.out.println("the number "+num+" is not Divisible by 5");
        }
    }
}
