
    
import java.util.*;
public class CombinationSum2 {

    static void solve(int arr[], int target, int index,
                      ArrayList<Integer> temp) {

        // Target complete ho gaya
        if (target == 0) {
            System.out.println(temp);
            return;
        }

        for (int i = index; i < arr.length; i++) {

            // Duplicate elements skip karo
            if (i > index && arr[i] == arr[i - 1]) {
                continue;
            }

            // Target se bada element hai
            if (arr[i] > target) {
                break;
            }

            // Element select karo
            temp.add(arr[i]);

            // Next index par jao
            solve(arr, target - arr[i], i + 1, temp);

            // Backtracking
            temp.remove(temp.size() - 1);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        Arrays.sort(arr);

        ArrayList<Integer> temp = new ArrayList<>();

        solve(arr, target, 0, temp);

        sc.close();
    }
}


