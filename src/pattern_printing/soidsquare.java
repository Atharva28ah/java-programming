package pattern_printing;
import java.util.Scanner;
public class soidsquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows & coloums");
        int m = sc.nextInt();
        for (int i = 1; i <= m; i++) {//rows
            for (int j = 1; j <= m; j++) {//coloums
                System.out.print("* ");
            }
            System.out.println();//enter
        }
    }
}


