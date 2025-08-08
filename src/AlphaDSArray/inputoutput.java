package AlphaDSArray;
import java.util.Scanner;
public class inputoutput {
    public static void main(String[] args) {
        int marks[]=new int [50];
        Scanner scanner = new Scanner(System.in);
        marks[0]=scanner.nextInt();
        marks[1]=scanner.nextInt();
        marks[2]=scanner.nextInt();
        System.out.println("phy:"+marks[0]);
        System.out.println("chem:"+marks[1]);
        System.out.println("maths:"+marks[2]);
        marks[2]=100;//marks[2]=marks[2]+1 also we can write
        System.out.println("maths:"+marks[2]);

        //to print percentage
        int percentage=(marks[0]+marks[1]+marks[2])/3;
        System.out.println("percentage :"+percentage+"%");

        //to print length of array
        System.out.println("length of array:"+marks.length);

    }

}
