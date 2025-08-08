package loops;
import java.util.Scanner;
public class gp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter N ");//for series  1 2 4 8 76 32
        int n = sc.nextInt();
//        int a=1 ,r=2;
//        for (int i = 1; i <= n; i++) {
//            System.out.println(a+" ");
//            a*=r;
        //3 12 48 192 . ... .
        int a=3, r=4;
        for (int i = 1; i <= n; i++) {
            System.out.println(a+" ");
            a*=r;
        }
    }
}
