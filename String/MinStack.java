
import java.util.Stack;

public class MinStack {
    public static void main(String[] args) {

        Stack<Integer> st = new Stack<>();
        Stack<Integer> min = new Stack<>();

        st.push(-2);
        min.push(-2);

        st.push(0);
        min.push(Math.min(0, min.peek()));

        st.push(-3);
        min.push(Math.min(-3, min.peek()));

        System.out.println(min.peek());

        st.pop();
        min.pop();

        System.out.println(st.peek());
        System.out.println(min.peek());
    }
}
