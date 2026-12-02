package workshop.task_1_2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class FactorialTest {

    @Test
    public void factorial_EdgeParameter() {
        long i = 1;
        assertEquals(1, Factorial.factorial(i));
    }

    @Test
    public void factorial_NormalParameter() {
        long i = 5;
        assertEquals(120, Factorial.factorial(i));
    }

    // Додатково: варіант 1 (iterate + limit) дає ті самі результати, 0! = 1, 20! — максимум для long
    @Test
    public void factorial_BothOptionsMatch() {
        for (long i = 0; i <= 20; i++) {
            assertEquals(Factorial.factorial(i), Factorial.factorialIterate(i));
        }
        assertEquals(1, Factorial.factorial(0));
        assertEquals(2_432_902_008_176_640_000L, Factorial.factorial(20));
    }

    @Test
    public void factorial_InvalidArgument() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(21));
    }
}
