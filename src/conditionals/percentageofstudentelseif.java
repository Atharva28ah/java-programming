package conditionals;
import java.util.Scanner;
public class percentageofstudentelseif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student Marks: ");
        int marks = sc.nextInt();
        if (100>marks && marks>90) {
            System.out.println("Excellent");
        }
        else if(90>marks && marks>80) {
            System.out.println(" VeryGood");
        }
        else if(80>marks && marks>70) {
            System.out.println("Good");
        }
        else if(70>marks && marks>60) {
            System.out.println("Can Do Better");
        }
        else if(60>marks && marks>50) {
            System.out.println("Average");
        }
        else if(50>marks && marks>40) {
            System.out.println("Below Average");
        }
        else if(40>marks) {
            System.out.println("fail");
        }
    }
}
