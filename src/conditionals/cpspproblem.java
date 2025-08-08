package conditionals;
import java.util.Scanner;
public class cpspproblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Entre cost price");
        double cost = sc.nextDouble();
        System.out.println("Entre selling price");
        double selling = sc.nextDouble();
        if (cost < selling) {
            System.out.println("profit");
            double profit = selling-cost;
            System.out.println("profit is " + profit);
            }

        else {
            System.out.println("loss");
            double loss = cost-selling;
            System.out.println("loss is " + loss);
        }
    }
}
