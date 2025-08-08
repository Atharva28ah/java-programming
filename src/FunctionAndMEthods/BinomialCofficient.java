package FunctionAndMEthods;
import java.util.*;
public class BinomialCofficient {
    public static int Factorial(int a){
        int f=1;
        for(int i=1;i<=a;i++){
            f=f*i;
        }
        return f;
    }
  public static int bc(int n,int r){
        int facn=Factorial(n);
        int facr=Factorial(r);
        int facnmr=Factorial(n-r);
        int bc=facn/(facr*facnmr);
        return bc;
  }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a=scanner.nextInt();
        int b=scanner.nextInt();
        System.out.println(bc(a,b));
    }
}
