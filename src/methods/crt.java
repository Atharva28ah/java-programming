package methods;
import java.util.Scanner;

public class crt{
    public static int add(int x,int y){
        int sum=x+y;
        System.out.println(sum);
        return(sum);
    }
    public static int mul(int x,int y){
        int mul=x*y;
        System.out.println(mul);
        return(mul);

    }
    public static int sub(int x,int y){
        int sub=x-y;
        System.out.println(sub);
        return(sub);
    }
    public static int div(int x, int y){
        int div=x/y;
        System.out.println(div);
        return (div);
    }
    public static void main(String[] args) {
        System.out.println("for add press 1");
        System.out.println("for sub press 2");
        System.out.println("for mul press 3");
        System.out.println("for div press 4");
        Scanner scanner = new Scanner(System.in);
        int operation = scanner.nextInt();

        System.out.println("enter first value x:");
        int x = scanner.nextInt();
        System.out.println("enter the second value y:");
        int y = scanner.nextInt();
        int cal=operation;
        switch(cal){
            case 1:
                add(x,y);
                break;
            case 2:
                sub(x,y);
                break;
            case 3:
                mul(x,y);
                break;
            case 4:
                div(x,y);
                break;
        }



    }
}
