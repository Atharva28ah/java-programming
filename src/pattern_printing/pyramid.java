package pattern_printing;
import java.util.Scanner;
public class pyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1;j <= n-i; j++) {//spaces
                System.out.print("  " + " ");
            }
            for (int j = 1; j <= 2*i-1 ; j++) {//staes
                System.out.print("* " + " ");//for nuo.put*=j and for alphabet put *=(char)(j+64)
            }
            System.out.println();

        }
    }
}
