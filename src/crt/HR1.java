package crt;
import java.util.Scanner;
public class HR1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int m = scanner.nextInt();
        if(m%2!=0){
            System.out.println("Wired");
        }
        if(m%2==0&&2<m && m<5){
            System.out.println("Not Wired");
        }
        if (m%2==0&&6<=m &&m <=20){
            System.out.println("Wired");
        }
        if(m%2==0&&m>20){
            System.out.println("Not Wired");
        }
    }
}
