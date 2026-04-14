import org.junit.Test;
import static org.junit.Assert.*;

/**
 * UC19: Binary Search Test Cases.
 */
public class UC19_BinarySearchTest {

    @Test
    public void testBinarySearch_BogieFound() {
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        boolean found = BogieBinarySearch.binarySearchBogieId(bogieIds, "BG309");
        assertTrue("BG309 should be found", found);
    }

    @Test
    public void testBinarySearch_BogieNotFound() {
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        boolean found = BogieBinarySearch.binarySearchBogieId(bogieIds, "BG999");
        assertFalse("BG999 should not be found", found);
    }

    @Test
    public void testBinarySearch_FirstElementMatch() {
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        boolean found = BogieBinarySearch.binarySearchBogieId(bogieIds, "BG101");
        assertTrue("BG101 should be found", found);
    }

    @Test
    public void testBinarySearch_LastElementMatch() {
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        boolean found = BogieBinarySearch.binarySearchBogieId(bogieIds, "BG550");
        assertTrue("BG550 should be found", found);
    }

    @Test
    public void testBinarySearch_SingleElementArray() {
        String[] bogieIds = {"BG101"};
        boolean found = BogieBinarySearch.binarySearchBogieId(bogieIds, "BG101");
        assertTrue("BG101 should be found in single-element array", found);
    }

    @Test
    public void testBinarySearch_EmptyArray() {
        String[] bogieIds = {};
        boolean found = BogieBinarySearch.binarySearchBogieId(bogieIds, "BG101");
        assertFalse("Search in empty array should return false", found);
    }

    @Test
    public void testBinarySearch_UnsortedInputHandled() {
        String[] bogieIds = {"BG309", "BG101", "BG550", "BG205", "BG412"};
        boolean found = BogieBinarySearch.binarySearchBogieId(bogieIds, "BG205");
        assertTrue("Unsorted input should be sorted before binary search", found);
    }
}