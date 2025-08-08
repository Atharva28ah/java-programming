package pattern_printing;
import java.util.Scanner;
public class floydstriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the triangle");
        int a = 1;
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(a + " ");
                a++;//for next question only put j=i
            }
            System.out.println();
        }
    }
}
