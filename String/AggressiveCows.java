
import java.util.*;

public class AggressiveCows {
    public static void main(String[] args) {

        int[] stalls = {1, 2, 8, 4, 9};
        int k = 3;

        Arrays.sort(stalls); // Stalls ko sort kiya

        int n = stalls.length;

        int start = 1;
        int end = stalls[n - 1] - stalls[0];

        int ans = 0;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            int cows = 1;
            int last = stalls[0];

            for (int i = 1; i < n; i++) {

                if (stalls[i] - last >= mid) {
                    cows++;
                    last = stalls[i];
                }
            }

            if (cows >= k) {
                ans = mid;
                start = mid + 1;
            } 
            else {
                end = mid - 1;
            }
        }

        System.out.println(ans);
    }
}
