package conditionals;
import java.util.Scanner;
public class elseif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the rectangle");
        double length = sc.nextDouble();
        System.out.println("Enter the width of the rectangle");
        double width = sc.nextDouble();
        double area = length * width;
        double perimeter = 2 * (length +width);
        if (area > perimeter) {
            System.out.println("The area is greater than the perimeter of the rectangle");
            System.out.println("The perimeter is " + perimeter);
            System.out.println("the area is "+area);
        }
        else if (perimeter > area) {
            System.out.println("The area is less than the perimeter of the rectangle");
            System.out.println("The perimeter is " + perimeter);
            System.out.println("the area is "+area);
        }
        else {
            System.out.println("The area and perimeter are equal");
        }
    }
}
