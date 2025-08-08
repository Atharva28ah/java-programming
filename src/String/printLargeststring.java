package String;
import java.util.*;
public class printLargeststring {
    public static void main(String[] args) {
        String Fruits[]={"apple","mango","banana"};
        String largest=Fruits[0];
        for(int i=0;i< Fruits.length;i++){
            if(largest.compareTo(Fruits[i])<0){
                largest=Fruits[i];
            }

        }
        System.out.println(largest);
    }
}
