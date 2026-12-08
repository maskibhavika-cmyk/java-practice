
import java.util.*;

class InorderNode {
    int data;
    InorderNode left, right;

    InorderNode(int data) {
        this.data = data;
    }
}

public class Inorder {
    public static void main(String[] args) {

        InorderNode root = new InorderNode(1);
        root.left = new InorderNode(2);
        root.right = new InorderNode(3);
        root.left.left = new InorderNode(4);
        root.left.right = new InorderNode(5);

        Stack<InorderNode> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();

        InorderNode curr = root;

        while (curr != null || !st.isEmpty()) {

            while (curr != null) {
                st.push(curr);
                curr = curr.left;
            }

            curr = st.pop();
            ans.add(curr.data);

            curr = curr.right;
        }

        System.out.println(ans);
    }
}
