package methods;
import java.util.Scanner;

public class addtwonumb {
     int sum(int a, int b){
        int ans =  a +  b;
        return ans;
    }

    public static void main(String[] args) {
         addtwonumb obj= new addtwonumb();
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println("sum of input number is");





       int ans =obj.sum(a,b);
        System.out.println(ans);
    }
}
