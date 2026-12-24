
import java.util.*;

public class LetterCombinations {
    public static void main(String[] args) {
        String digits = "23";

        String[] phone = {
            "", "", "abc", "def", "ghi", "jkl",
            "mno", "pqrs", "tuv", "wxyz"
        };

        List<String> ans = new ArrayList<>();
        ans.add("");

        for (int i = 0; i < digits.length(); i++) {
            String letters = phone[digits.charAt(i) - '0'];

            List<String> temp = new ArrayList<>();

            for (String s : ans) {
                for (int j = 0; j < letters.length(); j++) {
                    temp.add(s + letters.charAt(j));
                }
            }

            ans = temp;
        }

        System.out.println(ans);
    }
}
