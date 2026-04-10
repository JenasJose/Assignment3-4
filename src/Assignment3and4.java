import java.util.*;

// Client class
class Client {
    String name;
    int riskScore;
    double accountBalance;

    Client(String name, int riskScore, double accountBalance) {
        this.name = name;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }
}

public class Assignment3and4 {

    // 🔵 Bubble Sort (Ascending by riskScore)
    static void bubbleSort(Client[] arr) {
        int n = arr.length;
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    // swap
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;

                    // Visualization of swap
                    System.out.println("Swapped: " + arr[j].name + " <-> " + arr[j+1].name);
                }
            }
        }

        System.out.println("Total Swaps: " + swaps);
    }

    // 🟢 Compare for Insertion Sort (DESC riskScore + accountBalance)
    static boolean compare(Client a, Client b) {
        if (a.riskScore == b.riskScore)
            return a.accountBalance > b.accountBalance; // higher balance first
        return a.riskScore > b.riskScore; // DESC
    }

    // 🟢 Insertion Sort (DESC)
    static void insertionSort(Client[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            Client key = arr[i];
            int j = i - 1;

            while (j >= 0 && compare(key, arr[j])) {
                arr[j + 1] = arr[j]; // shift
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // 🔴 Top K highest risk clients
    static void printTopK(Client[] arr, int k) {
        System.out.println("\nTop " + k + " Highest Risk Clients:");
        for (int i = 0; i < Math.min(k, arr.length); i++) {
            System.out.println(arr[i].name + " (" + arr[i].riskScore + ")");
        }
    }

    // 🧪 Main
    public static void main(String[] args) {

        Client[] clients = {
                new Client("clientC", 80, 5000),
                new Client("clientA", 20, 10000),
                new Client("clientB", 50, 7000)
        };

        // -------- Bubble Sort --------
        Client[] bubbleArr = clients.clone();
        System.out.println("Bubble Sort (Ascending):");
        bubbleSort(bubbleArr);

        System.out.print("Sorted: ");
        for (Client c : bubbleArr)
            System.out.print(c.name + ":" + c.riskScore + " ");
        System.out.println();

        // -------- Insertion Sort --------
        Client[] insertionArr = clients.clone();
        insertionSort(insertionArr);

        System.out.print("\nInsertion Sort (DESC): ");
        for (Client c : insertionArr)
            System.out.print(c.name + ":" + c.riskScore + " ");
        System.out.println();

        // -------- Top K Clients --------
        printTopK(insertionArr, 10);
    }
}