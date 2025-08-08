package video4;
import java.util.Scanner;
public interface productofdigitofagivennum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt();
        int p= 1;
        while(num!=0) {
            int ld=num%10;
            p=p*ld;
            num=num/10;
        }
        System.out.println(p);
    }
}
