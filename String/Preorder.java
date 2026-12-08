
import java.util.*;

class TreeNode {
    int data;
    TreeNode left, right;

    TreeNode(int data) {
        this.data = data;
    }
}

public class Preorder {
    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        Stack<TreeNode> st = new Stack<>();
        ArrayList<Integer> ans = new ArrayList<>();

        st.push(root);

        while (!st.isEmpty()) {
            TreeNode curr = st.pop();
            ans.add(curr.data);

            if (curr.right != null)
                st.push(curr.right);

            if (curr.left != null)
                st.push(curr.left);
        }

        System.out.println(ans);
    }
}
