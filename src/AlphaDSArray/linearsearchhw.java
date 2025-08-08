package AlphaDSArray;
import java.util.Scanner;
public class linearsearchhw {
    public static int linearsearch(String menu[],String key){
        for (int i=0;i< menu.length;i++){
            if(menu[i]==key){
                return i;
            }
        }
        return 0;
    }
    public static void main(String[] args) {
        String menu[]={"pavbhaji","icecream","cholebhature","paratha","puri bhaji"};
        String key="icecream";
        int index=linearsearch(menu,key);
        if(index==0){
            System.out.println("index not found");
        }else {
            System.out.println("found at index :"+index);
        }

    }
}
