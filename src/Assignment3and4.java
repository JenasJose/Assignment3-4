import java.util.*;

// Log class
class Log {
    String accountId;

    Log(String accountId) {
        this.accountId = accountId;
    }
}

public class Assignment3and4 {

    // 🔵 Linear Search (First & Last Occurrence)
    static void linearSearch(Log[] arr, String target) {
        int first = -1, last = -1;
        int comparisons = 0;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i].accountId.equals(target)) {
                if (first == -1) first = i;
                last = i;
            }
        }

        System.out.println("\nLinear Search:");
        if (first != -1) {
            System.out.println("First occurrence: " + first);
            System.out.println("Last occurrence: " + last);
        } else {
            System.out.println("Not found");
        }
        System.out.println("Comparisons: " + comparisons);
    }

    // 🟢 Binary Search (Find any occurrence)
    static int binarySearch(Log[] arr, String target) {
        int low = 0, high = arr.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            int cmp = arr[mid].accountId.compareTo(target);

            if (cmp == 0) {
                System.out.println("Binary Search Comparisons: " + comparisons);
                return mid;
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Binary Search Comparisons: " + comparisons);
        return -1;
    }

    // 🟢 Count occurrences using Binary Search expansion
    static int countOccurrences(Log[] arr, String target, int index) {
        if (index == -1) return 0;

        int count = 1;

        // left side
        int i = index - 1;
        while (i >= 0 && arr[i].accountId.equals(target)) {
            count++;
            i--;
        }

        // right side
        i = index + 1;
        while (i < arr.length && arr[i].accountId.equals(target)) {
            count++;
            i++;
        }

        return count;
    }

    // 🔴 Sort logs by accountId (required for Binary Search)
    static void sortLogs(Log[] arr) {
        Arrays.sort(arr, (a, b) -> a.accountId.compareTo(b.accountId));
    }

    // 🧪 Main
    public static void main(String[] args) {

        Log[] logs = {
                new Log("accB"),
                new Log("accA"),
                new Log("accB"),
                new Log("accC")
        };

        String target = "accB";

        // -------- Linear Search --------
        linearSearch(logs, target);

        // -------- Sort for Binary Search --------
        sortLogs(logs);

        System.out.print("\nSorted Logs: ");
        for (Log l : logs)
            System.out.print(l.accountId + " ");
        System.out.println();

        // -------- Binary Search --------
        int index = binarySearch(logs, target);

        if (index != -1) {
            System.out.println("Binary Search Found at index: " + index);

            int count = countOccurrences(logs, target, index);
            System.out.println("Total occurrences: " + count);
        } else {
            System.out.println("Not found");
        }
    }
}