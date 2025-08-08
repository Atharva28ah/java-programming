package conditionals;
import java.util.Scanner;
public class agecomparision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the age of Ram");
        int a = sc.nextInt();
        System.out.println("Enter the age of Shyam");
        int b = sc.nextInt();
        System.out.println("Enter the age of Ajay");
        int c = sc.nextInt();
        if (a>b && a>c){
            System.out.println("Ram is the youngest of three");
        }
        else if (b>a && b>c){
            System.out.println("Shyam is the youngest of two");
        }
        else {
            System.out.println("Ajay is the youngest of three");
        }

    }
}
