
import java.util.Stack;

public class ValidParentheses {

    public static void main(String[] args) {

        String s = "({[]})";

        Stack<Character> st = new Stack<>();

        boolean valid = true;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // Opening bracket
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            }

            // Closing bracket
            else {

                if (st.isEmpty()) {
                    valid = false;
                    break;
                }

                char top = st.pop();

                if (ch == ')' && top != '(') {
                    valid = false;
                    break;
                }

                if (ch == '}' && top != '{') {
                    valid = false;
                    break;
                }

                if (ch == ']' && top != '[') {
                    valid = false;
                    break;
                }
            }
        }

        if (!st.isEmpty()) {
            valid = false;
        }

        System.out.println(valid);
    }
}
