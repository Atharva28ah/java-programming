package FunctionAndMEthods;
import java.util.*;
public class sum {
    public static int sum(int a,int b){
        int sum=a+b;
        return sum;

    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a=scanner.nextInt();
        int b=scanner.nextInt();
        System.out.println(sum(a,b));
    }
}
