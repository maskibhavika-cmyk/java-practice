
import java.util.*;

public class FirstNonRepeating {

    public static void main(String[] args) {

        String s = "aabc";

        Queue<Character> q = new LinkedList<>();

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            freq[ch - 'a']++;

            q.add(ch);

            while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
                q.remove();
            }

            if (q.isEmpty()) {
                System.out.print("#");
            } else {
                System.out.print(q.peek());
            }
        }
    }
}
