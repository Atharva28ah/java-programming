package video4;
import java.util.Scanner;
public interface reverse{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt();
        int rev= 0;
        while(num!=0) {
            int ld=num%10;
            rev=rev*10;
            rev=rev+ld;
            num=num/10;

        }
        System.out.println(rev);
    }
}
