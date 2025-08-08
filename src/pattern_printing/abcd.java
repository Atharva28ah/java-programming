package pattern_printing;
import java.util.Scanner;
public class abcd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        for (int i = 65; i <= n+64; i++) {//small i=97;i<=96;i++
            for (int j = 65; j <= n+64; j++) {
                System.out.print((char )j+" ");//aaaaa bbbbb put j=i
            }
            System.out.println();
        }

    }
}
