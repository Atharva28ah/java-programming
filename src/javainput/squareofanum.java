package javainput;
import java.util.Scanner;
public class squareofanum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int Square = num*num;
        System.out.println("Square of "+num+" is "+Square);

    }
}
