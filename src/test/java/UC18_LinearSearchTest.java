import org.junit.Test;
import static org.junit.Assert.*;

/**
 * UC18: Linear Search Test Cases
 */
public class UC18_LinearSearchTest {

    /**
     * Verifies that the system successfully identifies an existing bogie ID.
     */
    @Test
    public void testSearch_BogieFound() {
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        boolean found = BogieLinearSearch.searchBogieId(bogieIds, "BG309");
        assertTrue("BG309 should be found", found);
    }

    /**
     * Verifies that the system returns a negative result when bogie ID does not exist.
     */
    @Test
    public void testSearch_BogieNotFound() {
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        boolean found = BogieLinearSearch.searchBogieId(bogieIds, "BG999");
        assertFalse("BG999 should not be found", found);
    }

    /**
     * Verifies first-element early termination behavior.
     */
    @Test
    public void testSearch_FirstElementMatch() {
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        boolean found = BogieLinearSearch.searchBogieId(bogieIds, "BG101");
        assertTrue("BG101 should be found at first position", found);

        int index = BogieLinearSearch.searchBogieIdIndex(bogieIds, "BG101");
        assertEquals("BG101 index should be 0", 0, index);
    }

    /**
     * Verifies last-element search behavior.
     */
    @Test
    public void testSearch_LastElementMatch() {
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        boolean found = BogieLinearSearch.searchBogieId(bogieIds, "BG550");
        assertTrue("BG550 should be found at last position", found);

        int index = BogieLinearSearch.searchBogieIdIndex(bogieIds, "BG550");
        assertEquals("BG550 index should be 4", 4, index);
    }

    /**
     * Verifies single-element array handling.
     */
    @Test
    public void testSearch_SingleElementArray() {
        String[] bogieIds = {"BG101"};
        boolean found = BogieLinearSearch.searchBogieId(bogieIds, "BG101");
        assertTrue("BG101 should be found in single-element array", found);
    }
}