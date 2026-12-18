
import java.util.*;

public class LongestSubstring {
    public static void main(String[] args) {

        String s = "abcabcbb";

        int max = 0;

        for (int i = 0; i < s.length(); i++) {

            String temp = "";

            for (int j = i; j < s.length(); j++) {

                char ch = s.charAt(j);

                if (temp.contains(String.valueOf(ch))) {
                    break;
                }

                temp = temp + ch;

                max = Math.max(max, temp.length());
            }
        }

        System.out.println(max);
    }
}
