package workshop.task_1_2;

import java.util.stream.LongStream;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class Factorial {

    /**
     * Task 1.2, варіант 2: LongStream.rangeClosed + reduce.
     * Добуток чисел 1..i; для i = 0 діапазон порожній і reduce повертає початкове значення 1.
     */
    public static long factorial(long i) {
        checkArgument(i);
        return LongStream.rangeClosed(1, i)
                .reduce(1, (a, b) -> a * b);
    }

    /**
     * Task 1.2, варіант 1: LongStream.iterate + limit + reduce.
     * Нескінченний потік 1, 2, 3, ... обрізаємо до перших i елементів.
     */
    public static long factorialIterate(long i) {
        checkArgument(i);
        return LongStream.iterate(1, n -> n + 1)
                .limit(i)
                .reduce(1, (a, b) -> a * b);
    }

    // 20! = 2 432 902 008 176 640 000 — найбільший факторіал, що вміщується в long
    private static void checkArgument(long i) {
        if (i < 0 || i > 20) {
            throw new IllegalArgumentException("Факторіал рахується для 0..20, отримано: " + i);
        }
    }
}
