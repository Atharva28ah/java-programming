package conditionals;
//import java.util.Scanner;
//public class divisibleby5or3butnot15 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter number");
//        int n = sc.nextInt();
//        if (n % 5 == 0 || n % 3 == 0) {
//            if (n % 15 != 0){
//                System.out.println("the number is Divisible by 5 and 3 but not 15");
//            }
//            else {
//                System.out.println("not ,matching");
//            }
//        }
//        else {
//            System.out.println("not matching");
//        }
//    }
//}
//without nesting
import java.util.Scanner;
public class divisibleby5or3butnot15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int n = sc.nextInt();
        if ((n % 5 == 0 || n % 3 == 0) && n%15!=0) {
            System.out.println("Divisible by 5 or 3 but not of 15");
        }
        else {
            System.out.println("not matching required condition");
        }
    }
}