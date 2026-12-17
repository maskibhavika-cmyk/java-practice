
import java.util.*;

class ConstructNode {
    int data;
    ConstructNode left, right;

    ConstructNode(int data) {
        this.data = data;
    }
}

public class ConstructTree {

    static int idx = 0;
    static HashMap<Integer, Integer> map = new HashMap<>();

    static ConstructNode build(int[] pre, int start, int end) {

        if (start > end)
            return null;

        int val = pre[idx++];
        ConstructNode root = new ConstructNode(val);

        int pos = map.get(val);

        root.left = build(pre, start, pos - 1);
        root.right = build(pre, pos + 1, end);

        return root;
    }

    public static void main(String[] args) {

        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder = {9, 3, 15, 20, 7};

        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }

        ConstructNode root = build(preorder, 0, inorder.length - 1);

        Queue<ConstructNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {

            ConstructNode curr = q.remove();

            System.out.print(curr.data + " ");

            if (curr.left != null)
                q.add(curr.left);

            if (curr.right != null)
                q.add(curr.right);
        }
    }
}
