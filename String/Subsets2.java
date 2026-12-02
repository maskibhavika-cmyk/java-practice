
    
import java.util.*;

public class Subsets2 {

    static List<List<Integer>> ans = new ArrayList<>();
    static List<Integer> temp = new ArrayList<>();

    static void solve(int[] nums, int index) {

        ans.add(new ArrayList<>(temp));

        for (int i = index; i < nums.length; i++) {

            // Duplicate element skip karo
            if (i > index && nums[i] == nums[i - 1]) {
                continue;
            }

            temp.add(nums[i]);

            solve(nums, i + 1);

            temp.remove(temp.size() - 1);
        }
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 2};

        Arrays.sort(nums);

        solve(nums, 0);

        System.out.println(ans);
    }
}

