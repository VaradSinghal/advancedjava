import java.util.*;

class Trade {
    String id;
    int volume;

    Trade(String id, int volume) {
        this.id = id;
        this.volume = volume;
    }

    public String toString() {
        return id + ":" + volume;
    }
}

public class TradeVolumeAnalysis {

    static void mergeSort(Trade[] arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    static void merge(Trade[] arr, int l, int m, int r) {
        Trade[] temp = new Trade[r - l + 1];
        int i = l, j = m + 1, k = 0;

        while (i <= m && j <= r)
            temp[k++] = arr[i].volume <= arr[j].volume ? arr[i++] : arr[j++];

        while (i <= m) temp[k++] = arr[i++];
        while (j <= r) temp[k++] = arr[j++];

        System.arraycopy(temp, 0, arr, l, temp.length);
    }

    static int partition(Trade[] arr, int l, int r) {
        int pivot = arr[r].volume;
        int i = l - 1;

        for (int j = l; j < r; j++)
            if (arr[j].volume > pivot) {
                i++;
                Trade t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
            }

        Trade t = arr[i + 1];
        arr[i + 1] = arr[r];
        arr[r] = t;

        return i + 1;
    }

    static void quickSort(Trade[] arr, int l, int r) {
        if (l < r) {
            int pi = partition(arr, l, r);
            quickSort(arr, l, pi - 1);
            quickSort(arr, pi + 1, r);
        }
    }

    public static void main(String[] args) {
        Trade[] trades = {
                new Trade("trade3", 500),
                new Trade("trade1", 100),
                new Trade("trade2", 300)
        };

        mergeSort(trades, 0, trades.length - 1);
        System.out.println("MergeSort: " + Arrays.toString(trades));

        quickSort(trades, 0, trades.length - 1);
        System.out.println("QuickSort Desc: " + Arrays.toString(trades));
    }
}