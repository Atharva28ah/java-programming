package String;
import java.util.*;
public class Question2 {
    public static float Path(String str) {//int because we want to return an integer
        int x = 0, y = 0;
        for (int i = 0; i < str.length(); i++) {
            char dir = str.charAt(i);
            //south
            if (dir == 'S') {
                y--;
            }
            //nort
            if (dir == 'N') {
                y++;
            }
            //east
            if (dir == 'E') {
                x++;
            }
            //West
             if(dir == 'W'){
                x--;
            }
        }
        int X2 = x * x;
        int Y2 = y * y;
        return (float) Math.sqrt(X2 + Y2);

    }


    public static void main(String[] args) {
        String str = "WNEENESENNN";
        System.out.println(Path(str));
    }
}
