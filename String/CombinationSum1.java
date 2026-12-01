
    
import java.util.*;

public class CombinationSum1 {
    

    static void solve(int arr[], int target, int index,
                      ArrayList<Integer> temp) {

        // Target complete ho gaya
        if (target == 0) {
            System.out.println(temp);
            return;
        }

        // Array ke bahar chale gaye
        if (index == arr.length) {
            return;
        }

        // Current element select karo
        if (arr[index] <= target) {

            temp.add(arr[index]);

            // Same index dobara use kar sakte hain
            solve(arr, target - arr[index], index, temp);

            // Backtracking
            temp.remove(temp.size() - 1);
        }

        // Current element skip karo
        solve(arr, target, index + 1, temp);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        ArrayList<Integer> temp = new ArrayList<>();

        solve(arr, target, 0, temp);

        sc.close();
    }
}

