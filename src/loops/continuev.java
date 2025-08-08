package loops;

public class continuev {
    public static void main(String[] args) {
        int i;
        for (i = 0; i < 100; i++) {
            if (i==14 || i==15 || i==16 || i==17 || i==18) continue;
                if (i%2==0 || i%3==0)
                    System.out.println(i);
            }
        }
    }

