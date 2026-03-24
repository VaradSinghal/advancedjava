import java.util.*;

public class RiskThresholdLookup {

    static int floor(int[] arr, int target) {
        int l = 0, r = arr.length - 1, ans = -1;

        while (l <= r) {
            int m = (l + r) / 2;
            if (arr[m] <= target) {
                ans = arr[m];
                l = m + 1;
            } else {
                r = m - 1;
            }
        }
        return ans;
    }

    static int ceil(int[] arr, int target) {
        int l = 0, r = arr.length - 1, ans = -1;

        while (l <= r) {
            int m = (l + r) / 2;
            if (arr[m] >= target) {
                ans = arr[m];
                r = m - 1;
            } else {
                l = m + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] risks = {10, 25, 50, 100};

        System.out.println("Floor(30): " + floor(risks, 30));
        System.out.println("Ceil(30): " + ceil(risks, 30));
    }
}