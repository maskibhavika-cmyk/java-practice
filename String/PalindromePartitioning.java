
import java.util.*;

public class PalindromePartitioning {

    static void solve(String s, int start,
                      ArrayList<String> current) {

        // Jab poori string complete ho jaaye
        if (start == s.length()) {
            System.out.println(current);
            return;
        }

        // String ke har possible part ko check karenge
        for (int i = start; i < s.length(); i++) {

            int left = start;
            int right = i;

            boolean isPalindrome = true;

            // Check palindrome
            while (left < right) {
                if (s.charAt(left) != s.charAt(right)) {
                    isPalindrome = false;
                    break;
                }
                left++;
                right--;
            }

            if (isPalindrome) {

                // Part select karna
                current.add(s.substring(start, i + 1));

                // Recursion call
                solve(s, i + 1, current);

                // Backtracking
                current.remove(current.size() - 1);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string:");
        String s = sc.nextLine();

        ArrayList<String> current = new ArrayList<>();

        solve(s, 0, current);

        sc.close();
    }
}


