import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Additional JUnit test for the Unit 8 campus navigation lab. */
public class Unit8StudentTest {

    @Test
    void hasPathReturnsTrueWhenStartEqualsGoal() {
        // Create a new campus navigation graph.
        Unit8Project campus = new Unit8Project();

        // Add one building, with no connecting walking paths.
        campus.addBuilding("Library");

        // A building should still be reachable from itself.
        assertTrue(campus.hasPath("Library", "Library"));
    }
}
