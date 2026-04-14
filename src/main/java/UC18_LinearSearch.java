import java.util.Arrays;
import java.util.Scanner;

/**
 * UC18: Linear Search for Bogie ID (Array-Based Searching)
 */
public class UC18_LinearSearch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};

        System.out.println("===== Train Consist Management App - UC18 =====");
        System.out.println("Linear Search for Bogie ID (Unsorted Array)");
        System.out.println();
        System.out.println("Available bogie IDs: " + Arrays.toString(bogieIds));
        System.out.print("Enter bogie ID to search: ");

        String searchKey = scanner.nextLine();

        int foundIndex = BogieLinearSearch.searchBogieIdIndex(bogieIds, searchKey);

        if (foundIndex >= 0) {
            System.out.println("Result: Bogie " + searchKey + " found at position " + foundIndex + ".");
        } else {
            System.out.println("Result: Bogie " + searchKey + " not found in the consist.");
        }

        System.out.println("Program continues...");
        scanner.close();
    }
}