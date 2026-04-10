import java.util.*;

// Transaction class
class Transaction {
    String id;
    double fee;
    String timestamp; // HH:MM

    Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }
}

public class Assignment3and4 {

    // 🔵 Bubble Sort (by fee)
    static void bubbleSort(ArrayList<Transaction> arr) {
        int n = arr.size();
        int passes = 0, swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            passes++;

            for (int j = 0; j < n - i - 1; j++) {
                if (arr.get(j).fee > arr.get(j + 1).fee) {
                    // swap
                    Transaction temp = arr.get(j);
                    arr.set(j, arr.get(j + 1));
                    arr.set(j + 1, temp);
                    swaps++;
                    swapped = true;
                }
            }

            if (!swapped) break; // early termination
        }

        System.out.println("\nBubble Sort -> Passes: " + passes + ", Swaps: " + swaps);
    }

    // 🟢 Comparison (fee + timestamp)
    static boolean compare(Transaction a, Transaction b) {
        if (a.fee == b.fee)
            return a.timestamp.compareTo(b.timestamp) < 0;
        return a.fee < b.fee;
    }

    // 🟢 Insertion Sort (fee + timestamp)
    static void insertionSort(ArrayList<Transaction> arr) {
        int n = arr.size();

        for (int i = 1; i < n; i++) {
            Transaction key = arr.get(i);
            int j = i - 1;

            while (j >= 0 && compare(key, arr.get(j))) {
                arr.set(j + 1, arr.get(j)); // shift
                j--;
            }
            arr.set(j + 1, key);
        }
    }

    // 🔴 Outlier Detection
    static void detectOutliers(ArrayList<Transaction> arr) {
        System.out.println("\nHigh-fee outliers (>50):");
        boolean found = false;

        for (Transaction t : arr) {
            if (t.fee > 50) {
                System.out.println(t.id + " fee=" + t.fee);
                found = true;
            }
        }

        if (!found)
            System.out.println("None");
    }

    // 🧪 Main Method
    public static void main(String[] args) {

        ArrayList<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));

        // -------- Bubble Sort --------
        ArrayList<Transaction> bubbleArr = new ArrayList<>(transactions);
        bubbleSort(bubbleArr);

        System.out.print("Bubble Sorted (fee): ");
        for (Transaction t : bubbleArr)
            System.out.print(t.id + ":" + t.fee + " ");
        System.out.println();

        // -------- Insertion Sort --------
        ArrayList<Transaction> insertionArr = new ArrayList<>(transactions);
        insertionSort(insertionArr);

        System.out.print("\nInsertion Sorted (fee+timestamp): ");
        for (Transaction t : insertionArr)
            System.out.print(t.id + ":" + t.fee + "@" + t.timestamp + " ");
        System.out.println();

        // -------- Outlier Detection --------
        detectOutliers(transactions);
    }
}