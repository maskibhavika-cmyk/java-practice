import java.util.*;

public class Permutations {

    public static void main(String[] args) {

        int[] nums = {1, 2, 3};

        List<List<Integer>> ans = new ArrayList<>();

        solve(nums, new ArrayList<>(), ans);

        System.out.println(ans);
    }

    public static void solve(int[] nums, List<Integer> temp,
                             List<List<Integer>> ans) {

        if (temp.size() == nums.length) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (temp.contains(nums[i])) {
                continue;
            }

            temp.add(nums[i]);

            solve(nums, temp, ans);

            temp.remove(temp.size() - 1);
        }
    }
}