
import java.util.*;

public class StackUsingQueue {

    Queue<Integer> q = new LinkedList<>();

    // Insert element
    void push(int x) {

        q.add(x);

        int size = q.size();

        // Move previous elements behind new element
        for (int i = 0; i < size - 1; i++) {
            q.add(q.remove());
        }
    }

    // Remove top element
    int pop() {
        return q.remove();
    }

    // Get top element
    int top() {
        return q.peek();
    }

    // Check empty
    boolean empty() {
        return q.isEmpty();
    }

    public static void main(String[] args) {

        StackUsingQueue s = new StackUsingQueue();

        s.push(10);
        s.push(20);
        s.push(30);

        System.out.println(s.pop());
        System.out.println(s.top());
        System.out.println(s.empty());
    }
}
