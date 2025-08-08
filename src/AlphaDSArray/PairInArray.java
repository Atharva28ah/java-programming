package AlphaDSArray;
import java.util.*;
public class PairInArray {
    public static void PrintPair(int numbers[]){
        int tpp=0;
        for(int i=0;i<numbers.length;i++){
            int curr=numbers[i];
            for(int j=i+1;j< numbers.length;j++){
                System.out.print("("+curr+","+numbers[j]+")");
                tpp++;
            }
            System.out.println();
        }
        System.out.println("Total number of pairs:"+tpp);
    }


    public static void main(String[] args) {
        int numbers[]={2,4,6,8,10};
        PrintPair(numbers);

    }
}
