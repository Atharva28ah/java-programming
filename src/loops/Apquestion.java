package loops;
import java.util.Scanner;
public class Apquestion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter N: ");
        int n = sc.nextInt();
        int a=(n-1)*2+1;
        for (int i = 1; i <= a; i+=2) {
            System.out.println(i);
        }
    }
}
