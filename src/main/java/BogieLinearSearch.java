/**
 * UC18: Linear Search Utility for Bogie IDs
 *
 * This class provides array-based linear search on unsorted bogie IDs.
 */
public class BogieLinearSearch {

    /**
     * Performs linear search for a bogie ID in an unsorted array.
     *
     * @param bogieIds Array of bogie IDs
     * @param searchKey Bogie ID to find
     * @return true if found, false otherwise
     */
    public static boolean searchBogieId(String[] bogieIds, String searchKey) {
        if (bogieIds == null || searchKey == null) {
            return false;
        }

        for (String bogieId : bogieIds) {
            if (searchKey.equals(bogieId)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Returns the index of bogie ID if found; otherwise -1.
     *
     * @param bogieIds Array of bogie IDs
     * @param searchKey Bogie ID to find
     * @return index of match or -1
     */
    public static int searchBogieIdIndex(String[] bogieIds, String searchKey) {
        if (bogieIds == null || searchKey == null) {
            return -1;
        }

        for (int i = 0; i < bogieIds.length; i++) {
            if (searchKey.equals(bogieIds[i])) {
                return i;
            }
        }

        return -1;
    }
}