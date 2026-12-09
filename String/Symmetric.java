
import java.util.*;

class SymNode {
    int data;
    SymNode left, right;

    SymNode(int data) {
        this.data = data;
    }
}

public class Symmetric {
    public static void main(String[] args) {

        SymNode root = new SymNode(1);
        root.left = new SymNode(2);
        root.right = new SymNode(2);
        root.left.left = new SymNode(3);
        root.left.right = new SymNode(4);
        root.right.left = new SymNode(4);
        root.right.right = new SymNode(3);

        Queue<SymNode> q = new LinkedList<>();
        q.add(root.left);
        q.add(root.right);

        boolean ans = true;

        while (!q.isEmpty()) {
            SymNode a = q.poll();
            SymNode b = q.poll();

            if (a == null && b == null) continue;

            if (a == null || b == null || a.data != b.data) {
                ans = false;
                break;
            }

            q.add(a.left);
            q.add(b.right);

            q.add(a.right);
            q.add(b.left);
        }

        System.out.println(ans);
    }
}
