package String;
import java.util.*;
public class Stringone {
    public static void printletter(String str){
        for (int i=0;i<str.length();i++){
            System.out.print(str.charAt(i)+" ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        char arr[]={'a','b','c','d'};
        String str="abcd";
        String str2=new String("xyz");
        //Strings in java are immutable
        Scanner scanner = new Scanner(System.in);
        String name;
        name=scanner.nextLine();
        System.out.println(name);
        System.out.println(name.length());
        // Concatenation to join string
        String name1="Atharva";
        String name2="Hadole";
        String Fullname=name1+" "+name2;
        System.out.println(Fullname);
        System.out.println(Fullname.length());
        System.out.println(Fullname.charAt(11));
        printletter(Fullname);



        

    }
}
