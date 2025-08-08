package conditionals;
import java.util.Scanner;
public class threeinputcompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first numbers: ");
        int a = sc.nextInt();
        System.out.println("Enter second numbers: ");
        int b = sc.nextInt();
        System.out.println("Enter third numbers: ");
        int c = sc.nextInt();
        if (a > b && a > c){
            System.out.println("The "+a+" is gratest");
        }
        else if (b > a && b > c){
            System.out.println("The "+b+" is gratest");
        }
        else if (c > a && c > b){
            System.out.println("The "+c+" is gratest");
        }
    }
}
