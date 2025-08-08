package BitsManipulation;
import java.util.*;
public class EvenorOdd {
    public static void Evenorodd(int n) {
        int bitmask = 1;
        if ((n & bitmask) == 0) {
            System.out.println("  even number");
        } else {
            System.out.println( "  odd number");
        }
    }

    public static void main(String[] args) {
        Evenorodd(3);
        Evenorodd(2);
        Evenorodd(4);
        Evenorodd(9);
    }
}