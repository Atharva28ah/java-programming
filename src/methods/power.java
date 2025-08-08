package methods;
import java.util.Scanner;
public class power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the num");
        double a = sc.nextDouble();
        System.out.println("Enter the power");
        double b = sc.nextDouble();
        System.out.println(Math.pow(a,b));
        System.out.println(Math.sqrt(16));
//        for(int i=1;i<=b;i++)
//            pow*=a;
//        System.out.println(pow);

    }
}
