package pattern_printing;
import java.util.Scanner;
public class numberinright {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j+" ");//for next question only put j=i
            }
            System.out.println();
        }
    }
}




