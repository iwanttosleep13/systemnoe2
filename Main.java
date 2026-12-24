import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    static final int COUNT = 1000;
    static final int DIVISOR = 14;
    public static void main(String[] args) throws FileNotFoundException {
        String file = "numbers.txt";
        if (args.length > 0) file = args[0];
        Scanner sc = new Scanner(new File(file));
        int max = -1, max2 = -1, max7 = -1, max14 = -1;
        int answer = -1;

        for (int i = 0; i < COUNT; i++) {
            int x = sc.nextInt();
            // сначала ищем пару с уже прочитанными числами
            if (max14 != -1) answer = Math.max(answer, x * max14);
            if (x % DIVISOR == 0 && max != -1) answer = Math.max(answer, x * max);
            if (x % 2 == 0 && max7 != -1) answer = Math.max(answer, x * max7);
            if (x % 7 == 0 && max2 != -1) answer = Math.max(answer, x * max2);

            max = Math.max(max, x);
            if (x % 2 == 0) max2 = Math.max(max2, x);
            if (x % 7 == 0) max7 = Math.max(max7, x);
            if (x % DIVISOR == 0) max14 = Math.max(max14, x);
        }
        sc.close();
        System.out.println("результат: " + answer);
    }
}
