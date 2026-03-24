import java.util.*;

class Transaction {
    String id;
    double fee;
    String timestamp;

    Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class TransactionFeeSorting {

    static void bubbleSortByFee(List<Transaction> list) {
        int passes = 0, swaps = 0;
        for (int i = 0; i < list.size() - 1; i++) {
            boolean swapped = false;
            passes++;
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Collections.swap(list, j, j + 1);
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        System.out.println("BubbleSort: " + list);
        System.out.println("Passes=" + passes + " Swaps=" + swaps);
    }

    static void insertionSortFeeTimestamp(List<Transaction> list) {
        for (int i = 1; i < list.size(); i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    (list.get(j).fee > key.fee ||
                            (list.get(j).fee == key.fee &&
                                    list.get(j).timestamp.compareTo(key.timestamp) > 0))) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
        System.out.println("InsertionSort: " + list);
    }

    static void printOutliers(List<Transaction> list) {
        for (Transaction t : list)
            if (t.fee > 50)
                System.out.println("High-fee outlier: " + t.id);
    }

    public static void main(String[] args) {
        List<Transaction> tx = new ArrayList<>(Arrays.asList(
                new Transaction("id1", 10.5, "10:00"),
                new Transaction("id2", 25.0, "09:30"),
                new Transaction("id3", 5.0, "10:15")
        ));

        bubbleSortByFee(tx);
        insertionSortFeeTimestamp(tx);
        printOutliers(tx);
    }
}