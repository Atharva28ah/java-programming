package mathsquestions;
import java.util.*;
public class straightlineslope {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter x1");
        double x1 = sc.nextDouble();
        System.out.println("Enter y1");
        double y1 = sc.nextDouble();
        System.out.println("Enter x2");
        double x2 = sc.nextDouble();
        System.out.println("Enter y2");
        double y2 = sc.nextDouble();
        System.out.println("Enter x3");
        double x3 = sc.nextDouble();
        System.out.println("Enter y3");
        double y3 = sc.nextDouble();
        double M1=(y2-y1)/(x2-x1);
        double M2=(y3-y2)/(x3-x2);
        if(M1==M2){
            System.out.println("the points are on straight line");
        }
        else {
            System.out.println("the points are not on straight line");
        }
    }
}
