package AlphaDSArray;
import java.util.Scanner;
public class linearsearch {
    public static int linearsearch(int numbers[],int key){
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]==key){
                return i;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int numbers[]={2,4,6,5,8,10,12,14,15,16};
        int key=10;
        int index =linearsearch(numbers,key);
        if (index==0){
            System.out.println("index not found");
        }else{
            System.out.println("key is found at "+index);
        }
    }
}
