
import java.util.Stack;

public class NextGreaterElementII {
    public static void main(String[] args) {

        int nums[] = {1, 2, 1};
        int n = nums.length;

        int ans[] = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            ans[i] = -1;
        }

        for (int i = 2 * n - 1; i >= 0; i--) {

            int index = i % n;

            while (!st.isEmpty() && st.peek() <= nums[index]) {
                st.pop();
            }

            if (i < n) {
                if (!st.isEmpty()) {
                    ans[index] = st.peek();
                }
            }

            st.push(nums[index]);
        }

        for (int i = 0; i < n; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}
