package loops;
import java.util.Scanner;
public class bonousquestion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your number: ");
        int num = sc.nextInt();
        int count=0;
        while(num!=0) {
            num/=10;
            count++;
        }
        System.out.println(count);


    }
}
