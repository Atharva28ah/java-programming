package FunctionAndMEthods;
import java.util.*;
public class ProductofAandB {
    public static int Multiply(int a, int b) {
        int product = a * b;
        return product;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println(Multiply(a, b));
    }
}

