import java.util.*;

public class Assignment3and4 {

    // 🔵 Linear Search (unsorted)
    static void linearSearch(int[] arr, int target) {
        int comparisons = 0;
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) {
                System.out.println("Linear Search: Found at index " + i);
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("Linear Search: Not found");

        System.out.println("Comparisons: " + comparisons);
    }

    // 🟢 Binary Search (find insertion point)
    static int findInsertionPoint(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;

            if (arr[mid] == target) {
                System.out.println("Binary Search Comparisons: " + comparisons);
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Binary Search Comparisons: " + comparisons);
        return low; // insertion point
    }

    // 🟢 Floor (largest ≤ target)
    static Integer floor(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        Integer floorVal = null;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target)
                return arr[mid];

            if (arr[mid] < target) {
                floorVal = arr[mid];
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return floorVal;
    }

    // 🟢 Ceiling (smallest ≥ target)
    static Integer ceiling(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        Integer ceilVal = null;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target)
                return arr[mid];

            if (arr[mid] > target) {
                ceilVal = arr[mid];
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ceilVal;
    }

    // 🧪 Main
    public static void main(String[] args) {

        int[] unsorted = {50, 10, 100, 25};
        int[] sorted = {10, 25, 50, 100};

        int target = 30;

        // -------- Linear Search --------
        linearSearch(unsorted, target);

        // -------- Binary Search --------
        int index = findInsertionPoint(sorted, target);
        System.out.println("\nInsertion Point for " + target + ": " + index);

        // -------- Floor & Ceiling --------
        Integer f = floor(sorted, target);
        Integer c = ceiling(sorted, target);

        System.out.println("Floor(" + target + "): " + f);
        System.out.println("Ceiling(" + target + "): " + c);
    }
}