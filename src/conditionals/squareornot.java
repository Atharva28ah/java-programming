package conditionals;
import java.util.Scanner;
public class squareornot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length:");
        int length = sc.nextInt();
        System.out.println("Enter width:");
        int width = sc.nextInt();
        if (length == width) {
            System.out.println("It is a square");
        }
        else {
            System.out.println("It is not a square");
        }
    }
}
