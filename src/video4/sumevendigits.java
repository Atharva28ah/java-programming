package video4;
import java.util.Scanner;
public interface sumevendigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt();
        int sum=0;
        while(num!=0) {
            int ld=num%10;
            if(num%2==0)
                sum=sum+ld;
            num=num/10;
        }
        System.out.println(sum);
    }
}