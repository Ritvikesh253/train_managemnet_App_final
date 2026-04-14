import java.util.Arrays;

/**
 * UC19: Binary Search Utility for Bogie IDs.
 */
public class BogieBinarySearch {

    /**
     * Searches a bogie ID using binary search. Input is copied and sorted first.
     *
     * @param bogieIds Array of bogie IDs (sorted or unsorted)
     * @param searchKey Bogie ID to find
     * @return true if found, false otherwise
     */
    public static boolean binarySearchBogieId(String[] bogieIds, String searchKey) {
        return binarySearchBogieIdIndex(bogieIds, searchKey) >= 0;
    }

    /**
     * Returns index position in sorted view of array if found; otherwise -1.
     *
     * @param bogieIds Array of bogie IDs (sorted or unsorted)
     * @param searchKey Bogie ID to find
     * @return sorted index when found, else -1
     */
    public static int binarySearchBogieIdIndex(String[] bogieIds, String searchKey) {
        if (bogieIds == null || searchKey == null || bogieIds.length == 0) {
            return -1;
        }

        String[] sorted = bogieIds.clone();
        Arrays.sort(sorted);

        int low = 0;
        int high = sorted.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int compare = searchKey.compareTo(sorted[mid]);

            if (compare == 0) {
                return mid;
            }

            if (compare < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return -1;
    }

    /**
     * Returns a sorted copy for reporting or display.
     *
     * @param bogieIds Array of bogie IDs
     * @return sorted copy (or empty array for null input)
     */
    public static String[] getSortedCopy(String[] bogieIds) {
        if (bogieIds == null) {
            return new String[0];
        }
        String[] sorted = bogieIds.clone();
        Arrays.sort(sorted);
        return sorted;
    }
}