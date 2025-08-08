package javainput;
import java.util.Scanner;//learn compl
public class areacirclewithinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);//learn compl
        System.out.println("Enter the radius of the circle");
        int radius = sc.nextInt();
        double pi=3.1415;
        double area = pi*radius * radius;
        System.out.println("Area is "+area);
    }
}
