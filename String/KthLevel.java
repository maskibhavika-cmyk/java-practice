
import java.util.*;

class KthNode {
    int data;
    KthNode left, right;

    KthNode(int data) {
        this.data = data;
    }
}

public class KthLevel {
    public static void main(String[] args) {

        KthNode root = new KthNode(1);
        root.left = new KthNode(2);
        root.right = new KthNode(3);
        root.left.left = new KthNode(4);
        root.left.right = new KthNode(5);
        root.right.left = new KthNode(6);
        root.right.right = new KthNode(7);

        int k = 2;

        Queue<KthNode> q = new LinkedList<>();
        q.add(root);

        int level = 1;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                KthNode curr = q.remove();

                if (level == k) {
                    System.out.print(curr.data + " ");
                }

                if (curr.left != null)
                    q.add(curr.left);

                if (curr.right != null)
                    q.add(curr.right);
            }

            if (level == k)
                break;

            level++;
        }
    }
}
