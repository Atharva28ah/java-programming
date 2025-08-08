package loops;

import java.util.Scanner;

public class perfectnumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter the number");
        int n= scanner.nextInt();
        int sum=0;
        for (int i = 1; i <= n; i++){
            if (n%i==0){
                sum=sum+i;
            }
        }
        if(n==sum){
            System.out.println("its a perfect number");
        }
        else{
            System.out.println("its is not a perfect number");
        }
    }
}
