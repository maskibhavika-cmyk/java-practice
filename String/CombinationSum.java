
import java.util.*;

public class CombinationSum {

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();

        find(candidates, target, 0, new ArrayList<>(), ans);

        return ans;
    }

    public static void find(int[] arr, int target, int index,
                            List<Integer> temp, List<List<Integer>> ans) {

        if (target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        if (index == arr.length || target < 0) {
            return;
        }

        temp.add(arr[index]);

        find(arr, target - arr[index], index, temp, ans);

        temp.remove(temp.size() - 1);

        find(arr, target, index + 1, temp, ans);
    }

    public static void main(String[] args) {

        int[] candidates = {2, 3, 6, 7};
        int target = 7;

        System.out.println(combinationSum(candidates, target));
    }
}
