package mathsquestions;

import java.util.Scanner;

public class originxaxisyaxis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter origin x axis: ");
        double x = sc.nextDouble();
        System.out.println("Enter origin y axis: ");
        double y = sc.nextDouble();
        if(x==0 && y==0){
            System.out.println("point on origin");
        }
        else if(x==0){
            System.out.println("point on y axis");
        }
        else if(y==0){
            System.out.println("point on x axis");
        }
        else{
            System.out.println("condition not matched");
        }
    }
}
