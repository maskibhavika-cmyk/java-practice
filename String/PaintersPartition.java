
import java.util.Scanner;
public class PaintersPartition {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of boards:");
        int n = sc.nextInt();

        System.out.println("Enter number of painters:");
        int m = sc.nextInt();

        int arr[] = new int[n];

        int low = 0;
        int high = 0;

        System.out.println("Enter board lengths:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            low = Math.max(low, arr[i]); // Maximum board length
            high = high + arr[i];       // Total board length
        }

        int ans = high;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int painters = 1;
            int time = 0;

            for (int i = 0; i < n; i++) {

                if (time + arr[i] <= mid) {
                    time = time + arr[i];
                } 
                else {
                    painters++;
                    time = arr[i];
                }
            }

            if (painters <= m) {
                ans = mid;
                high = mid - 1;
            } 
            else {
                low = mid + 1;
            }
        }

        System.out.println("Minimum time: " + ans);

        sc.close();
    }
}

