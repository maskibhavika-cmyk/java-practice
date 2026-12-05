
import java.util.*;

public class ReverseKQueue {

    public static  void  main(String[] args) {

        Queue<Integer>  q  = new LinkedList<>();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        int k = 3;

        Stack<Integer> st = new Stack<>();

        // Push first K elements into stack
        for (int i = 0; i < k; i++) {
            st.push(q.remove());
        }

        // Pop elements and add into queue
        while  (!st.isEmpty()) {
            q.add(st.pop());
        }

        // Move remaining elements to the end
        int size = q.size() - k;

        for  (int  i = 0; i < size; i++) {
            q.add(q.remove());
        }

        System.out.println(q);
    }
}
