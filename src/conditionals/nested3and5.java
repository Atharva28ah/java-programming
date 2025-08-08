package conditionals;
import java.util.Scanner;
public class nested3and5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Entre number: ");
        int num = sc.nextInt();
        if (num % 5 == 0 ) {
            if (num%3==0){
                System.out.println("the number is divisible by 5 and 3");
            }
            else {
                System.out.println("the number is not divisible by 3 and 5");
            }
        }
        else {
            System.out.println("the number is not divisible by 3 and 5");
        }

    }
}
