package FunctionAndMEthods;
import java.util.*;
public class BinaryToDecimal {
    public static void bintoDec(int binnum){
        int pow=0;
        int mynum=binnum;
        int decnumb=0;
        while(binnum>0){
            int lastdigit=binnum%10;
            decnumb=decnumb+(lastdigit*(int)Math.pow(2,pow));
            pow++;
            binnum=binnum/10;
        }
        System.out.println("decimal of"+mynum+"="+decnumb);
    }

    public static void main(String[] args) {
         bintoDec(111);
    }
}
