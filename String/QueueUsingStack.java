
import java.util.Stack;

public class QueueUsingStack {

    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();

    // Insert element
    void push(int x) {
        s1.push(x);
    }

    // Remove element
    int pop() {

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.pop();
    }

    // Get front element
    int peek() {

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.peek();
    }

    // Check queue is empty
    boolean empty() {
        return s1.isEmpty() && s2.isEmpty();
    }

    public static void main(String[] args) {

        QueueUsingStack q = new QueueUsingStack();

        q.push(10);
        q.push(20);
        q.push(30);

        System.out.println(q.pop());
        System.out.println(q.peek());
        System.out.println(q.empty());
    }
}
