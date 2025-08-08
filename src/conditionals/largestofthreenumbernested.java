package conditionals;
import java.util.Scanner;
public class largestofthreenumbernested {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first numbers: ");
        int a = sc.nextInt();
        System.out.println("Enter second numbers: ");
        int b = sc.nextInt();
        System.out.println("Enter third numbers: ");
        int c = sc.nextInt();
        if(a>b) {
            if (a > c) {
                System.out.println(a + " is greater");
            }
            //b<a<c
            else {
                System.out.println(c + " is greater");
            }
        }
        else {//a<b
                if (b>c){
                    System.out.println(b+" is greater");
                }
                else{
                    System.out.println(c+" is greater");
                }
            }
        }
    }

