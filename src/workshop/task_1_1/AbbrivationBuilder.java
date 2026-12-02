package workshop.task_1_1;

import java.util.List;
import java.util.Objects;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class AbbrivationBuilder {

    /**
     * Task 1.1: рядок з перших літер кожного слова списку.
     * null і порожні рядки пропускаються.
     */
    public static String build(List<String> list) {
        return list.stream()
                .filter(Objects::nonNull)               // відкидаємо null
                .filter(word -> !word.isEmpty())        // відкидаємо порожні рядки
                .map(word -> word.charAt(0))            // беремо першу літеру
                .collect(StringBuilder::new,            // постачальник: новий StringBuilder
                        StringBuilder::append,          // акумулятор: додає літеру
                        StringBuilder::append)          // об'єднувач (для паралельного потоку)
                .toString();
    }

}
