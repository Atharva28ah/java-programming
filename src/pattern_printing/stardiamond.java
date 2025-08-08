package pattern_printing;
import java.util.Scanner;
public class stardiamond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        int nsp = n - 1;//spaces
        int nst = 1;//stars
        for (int i = 1; i <= n; i++) {//lines
            for (int j = 1; j <= nsp; j++) {//spaces
                System.out.print("  " + "  ");
            }
            for (int j = 1; j <= nst; j++) {//stars
                System.out.print("* " + "  ");

            }
            nsp--;
            nst += 2;
            System.out.println();
        }
             nsp =  1;//spaces
             nst = 2*n-3;//stars
            for (int i = 1; i <= n-1; i++) {//lines
                for (int j = 1; j <= nsp; j++) {//spaces
                    System.out.print("  " + "  ");
                }
                for (int j = 1; j <= nst; j++) {//stars
                    System.out.print("* " + "  ");

                }
                nsp++;
                nst-=2;
                System.out.println();
        }
    }
}
