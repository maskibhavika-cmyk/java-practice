
import java.util.*;

class DistanceNode {
    int data;
    DistanceNode left, right;
    DistanceNode(int data) {
        this.data = data;
    }
}

public class MinimumDistance {
    public static void main(String[] args) {
        DistanceNode root = new DistanceNode(1);
        root.left = new DistanceNode(2);
        root.right = new DistanceNode(3);
        root.left.left = new DistanceNode(4);
        root.left.right = new DistanceNode(5);

        int p = 4, q = 5;

        HashMap<DistanceNode, DistanceNode> map = new HashMap<>();
        Queue<DistanceNode> que = new LinkedList<>();
        que.add(root);
        map.put(root, null);

        DistanceNode start = null, end = null;

        while (!que.isEmpty()) {
            DistanceNode curr = que.poll();

            if (curr.data == p) start = curr;
            if (curr.data == q) end = curr;

            if (curr.left != null) {
                map.put(curr.left, curr);
                que.add(curr.left);
            }
            if (curr.right != null) {
                map.put(curr.right, curr);
                que.add(curr.right);
            }
        }

        HashSet<DistanceNode> vis = new HashSet<>();
        que.add(start);
        vis.add(start);
        int count = 0;

        while (!que.isEmpty()) {
            int size = que.size();

            while (size-- > 0) {
                DistanceNode curr = que.poll();

                if (curr == end) {
                    System.out.println(count);
                    return;
                }

                if (curr.left != null && vis.add(curr.left))
                    que.add(curr.left);

                if (curr.right != null && vis.add(curr.right))
                    que.add(curr.right);

                DistanceNode par = map.get(curr);
                if (par != null && vis.add(par))
                    que.add(par);
            }
            count++;
        }
    }
}
