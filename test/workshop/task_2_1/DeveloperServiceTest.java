package workshop.task_2_1;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class DeveloperServiceTest {

    @Test
    public void getLanguages() {
        List<Developer> team = new ArrayList<>();
        Developer polyglot = new Developer("esoteric");
        polyglot.add("clojure");
        polyglot.add("scala");
        polyglot.add("groovy");
        polyglot.add("go");

        Developer busy = new Developer("pragmatic");
        busy.add("java");
        busy.add("javascript");

        team.add(polyglot);
        team.add(busy);

        List<String> teamLanguages = DeveloperService.getLanguages(team);

        assertTrue(teamLanguages.containsAll(polyglot.getLanguages()));
        assertTrue(teamLanguages.containsAll(busy.getLanguages()));
    }

    // Додатково: мова, якою володіють двоє, повертається один раз
    @Test
    public void getLanguages_NoDuplicates() {
        Developer first = new Developer("first");
        first.add("java");
        first.add("go");
        Developer second = new Developer("second");
        second.add("java");

        List<String> languages = DeveloperService.getLanguages(List.of(first, second));

        assertEquals(2, languages.size());
    }
}
