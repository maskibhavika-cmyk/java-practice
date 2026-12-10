
class SubNode {
    int data;
    SubNode left, right;

    SubNode(int data) {
        this.data = data;
    }
}

public class Subtree {
    public static void main(String[] args) {

        SubNode root = new SubNode(3);
        root.left = new SubNode(4);
        root.right = new SubNode(5);
        root.left.left = new SubNode(1);
        root.left.right = new SubNode(2);

        SubNode subRoot = new SubNode(4);
        subRoot.left = new SubNode(1);
        subRoot.right = new SubNode(2);

        java.util.Queue<SubNode> q = new java.util.LinkedList<>();
        q.add(root);

        boolean ans = false;

        while (!q.isEmpty()) {
            SubNode curr = q.poll();

            if (curr.data == subRoot.data) {
                java.util.Queue<SubNode> a = new java.util.LinkedList<>();
                java.util.Queue<SubNode> b = new java.util.LinkedList<>();

                a.add(curr);
                b.add(subRoot);

                boolean same = true;

                while (!a.isEmpty() && !b.isEmpty()) {
                    SubNode x = a.poll();
                    SubNode y = b.poll();

                    if (x == null && y == null) continue;

                    if (x == null || y == null || x.data != y.data) {
                        same = false;
                        break;
                    }

                    a.add(x.left);
                    b.add(y.left);

                    a.add(x.right);
                    b.add(y.right);
                }

                if (same && a.isEmpty() && b.isEmpty()) {
                    ans = true;
                    break;
                }
            }

            if (curr.left != null) q.add(curr.left);
            if (curr.right != null) q.add(curr.right);
        }

        System.out.println(ans);
    }
}
