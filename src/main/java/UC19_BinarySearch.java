import java.util.Arrays;
import java.util.Scanner;

/**
 * UC19: Binary Search for Bogie ID (Optimized Searching).
 */
public class UC19_BinarySearch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] bogieIds = {"BG309", "BG101", "BG550", "BG205", "BG412"};

        System.out.println("===== Train Consist Management App - UC19 =====");
        System.out.println("Binary Search for Bogie ID (Optimized Searching)");
        System.out.println();
        System.out.println("Input bogie IDs (possibly unsorted): " + Arrays.toString(bogieIds));

        String[] sorted = BogieBinarySearch.getSortedCopy(bogieIds);
        System.out.println("Sorted bogie IDs (required for binary search): " + Arrays.toString(sorted));
        System.out.print("Enter bogie ID to search: ");

        String searchKey = scanner.nextLine();
        int foundIndex = BogieBinarySearch.binarySearchBogieIdIndex(sorted, searchKey);

        if (foundIndex >= 0) {
            System.out.println("Result: Bogie " + searchKey + " found at sorted position " + foundIndex + ".");
        } else {
            System.out.println("Result: Bogie " + searchKey + " not found in the consist.");
        }

        System.out.println("Program continues...");
        scanner.close();
    }
}