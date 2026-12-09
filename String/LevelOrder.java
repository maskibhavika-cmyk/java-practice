
import java.util.*;

class LevelNode {
    int data;
    LevelNode left, right;

    LevelNode(int data) {
        this.data = data;
    }
}

public class LevelOrder {
    public static void main(String[] args) {

        LevelNode root = new LevelNode(3);
        root.left = new LevelNode(9);
        root.right = new LevelNode(20);
        root.right.left = new LevelNode(15);
        root.right.right = new LevelNode(7);

        Queue<LevelNode> q = new LinkedList<>();
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        q.add(root);

        while (!q.isEmpty()) {
            int size = q.size();
            ArrayList<Integer> list = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                LevelNode curr = q.poll();
                list.add(curr.data);

                if (curr.left != null)
                    q.add(curr.left);

                if (curr.right != null)
                    q.add(curr.right);
            }

            ans.add(list);
        }

        System.out.println(ans);
    }
}
