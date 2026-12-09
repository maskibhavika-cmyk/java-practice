
import java.util.*;

class PostNode {
    int data;
    PostNode left, right;

    PostNode(int data) {
        this.data = data;
    }
}

public class Postorder {
    public static void main(String[] args) {

        PostNode root = new PostNode(1);
        root.left = new PostNode(2);
        root.right = new PostNode(3);
        root.left.left = new PostNode(4);
        root.left.right = new PostNode(5);

        Stack<PostNode> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();

        st.push(root);

        while (!st.isEmpty()) {
            PostNode curr = st.pop();
            ans.add(curr.data);

            if (curr.left != null)
                st.push(curr.left);

            if (curr.right != null)
                st.push(curr.right);
        }

        Collections.reverse(ans);
        System.out.println(ans);
    }
}
