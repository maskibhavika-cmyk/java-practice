
import java.util.*;

public class GenerateParentheses {

    static List<String> ans = new ArrayList<>();

    static void generate(String s, int open, int close, int n) {

        if (s.length() == 2 * n) {
            ans.add(s);
            return;
        }

        if (open < n) {
            generate(s + "(", open + 1, close, n);
        }

        if (close < open) {
            generate(s + ")", open, close + 1, n);
        }
    }

    public static void main(String[] args) {

        int n = 3;

        generate("", 0, 0, n);

        System.out.println(ans);
    }
}
