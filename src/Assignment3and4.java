import java.util.*;

// Asset class
class Asset {
    String name;
    double returnRate;
    double volatility;

    Asset(String name, double returnRate, double volatility) {
        this.name = name;
        this.returnRate = returnRate;
        this.volatility = volatility;
    }
}

public class Assignment3and4 {

    // 🔵 Merge Sort (Ascending by returnRate - Stable)
    static void mergeSort(Asset[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    static void merge(Asset[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Asset[] L = new Asset[n1];
        Asset[] R = new Asset[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];

        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        // Stable merge
        while (i < n1 && j < n2) {
            if (L[i].returnRate <= R[j].returnRate) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1)
            arr[k++] = L[i++];

        while (j < n2)
            arr[k++] = R[j++];
    }

    // 🟢 Quick Sort (DESC returnRate + ASC volatility)
    static void quickSort(Asset[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // 🟢 Median-of-3 pivot selection
    static int medianOfThree(Asset[] arr, int low, int high) {
        int mid = (low + high) / 2;

        double a = arr[low].returnRate;
        double b = arr[mid].returnRate;
        double c = arr[high].returnRate;

        if ((a > b && a < c) || (a < b && a > c)) return low;
        else if ((b > a && b < c) || (b < a && b > c)) return mid;
        else return high;
    }

    static int partition(Asset[] arr, int low, int high) {
        int pivotIndex = medianOfThree(arr, low, high);

        // swap pivot to end
        Asset temp = arr[pivotIndex];
        arr[pivotIndex] = arr[high];
        arr[high] = temp;

        Asset pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (compare(arr[j], pivot)) {
                i++;
                Asset t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
            }
        }

        Asset t = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = t;

        return i + 1;
    }

    // Comparator: DESC returnRate + ASC volatility
    static boolean compare(Asset a, Asset b) {
        if (a.returnRate == b.returnRate)
            return a.volatility < b.volatility; // lower volatility first
        return a.returnRate > b.returnRate; // higher return first
    }

    // 🧪 Main
    public static void main(String[] args) {

        Asset[] assets = {
                new Asset("AAPL", 12, 5),
                new Asset("TSLA", 8, 9),
                new Asset("GOOG", 15, 4)
        };

        // -------- Merge Sort --------
        Asset[] mergeArr = assets.clone();
        mergeSort(mergeArr, 0, mergeArr.length - 1);

        System.out.print("Merge Sort (Ascending return): ");
        for (Asset a : mergeArr)
            System.out.print(a.name + ":" + a.returnRate + "% ");
        System.out.println();

        // -------- Quick Sort --------
        Asset[] quickArr = assets.clone();
        quickSort(quickArr, 0, quickArr.length - 1);

        System.out.print("\nQuick Sort (DESC return + ASC volatility): ");
        for (Asset a : quickArr)
            System.out.print(a.name + ":" + a.returnRate + "% ");
        System.out.println();
    }
}