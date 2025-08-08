package String;
import java.util.*;
public class substring {
    public static String substring(String str,int si,int ei){
        String substr="";
        for(int i=si;i<ei;i++){
            substr+=str.charAt(i);
        }
        return substr;

    }


    public static void main(String[] args) {
        //Substring
        String str="Helloworld";
        System.out.println(str.substring(0,7));//already present in java
        System.out.println(substring(str,3,5 ));
    }
}
