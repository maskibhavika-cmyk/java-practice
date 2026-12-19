
import java.util.*;

public class PhoneCombinations {
    public static void main(String[] args) {

        String digits = "23";

        String[] arr = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        List<String> ans = new ArrayList<>();

        if (digits.length() == 0) {
            System.out.println(ans);
            return;
        }

        ans.add("");

        for (int i = 0; i < digits.length(); i++) {

            int num = digits.charAt(i) - '0';

            List<String> temp = new ArrayList<>();

            for (String str : ans) {
                for (char ch : arr[num].toCharArray()) {
                    temp.add(str + ch);
                }
            }

            ans = temp;
        }

        System.out.println(ans);
    }
}
