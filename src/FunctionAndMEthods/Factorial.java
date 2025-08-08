package FunctionAndMEthods;
import java.util.*;
public class Factorial {
    public static int Factorial(int a){
        int f=1;
        for(int i=1;i<=a;i++){
            f=f*i;
        }
        return f;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a=scanner.nextInt();
        System.out.println(Factorial(a));
    }
}
