import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    static final int COUNT = 1000;
    static final int DIVISOR = 14;

    public static void main(String[] args) {
        String file = args.length > 0 ? args[0] : "numbers.txt";
        // по одному максимуму для каждого остатка
        int[] best = new int[DIVISOR];
        for (int i = 0; i < best.length; i++) best[i] = -1;
        int answer = -1;
        try (Scanner sc = new Scanner(new File(file))) {
            for (int i = 0; i < COUNT; i++) {
                if (!sc.hasNextInt()) {
                    System.out.println("в файле меньше 1000 чисел");
                    return;
                }
                int x = sc.nextInt();
                if (x < 0 || x > 10000) {
                    System.out.println("число не входит в диапазон 0..10000");
                    return;
                }
                for (int r = 0; r < DIVISOR; r++) {
                    if (best[r] >= 0 && (r * (x % DIVISOR)) % DIVISOR == 0) {
                        answer = Math.max(answer, best[r] * x);
                    }
                }
                // обновляем максимум после проверки, чтобы не брать одно число дважды
                int r = x % DIVISOR;
                if (x > best[r]) best[r] = x;
            }
            System.out.println("результат: " + answer);
        } catch (FileNotFoundException e) {
            System.out.println("файл не найден");
        }
    }
}
