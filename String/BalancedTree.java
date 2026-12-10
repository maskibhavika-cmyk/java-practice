
class BalanceNode {
    int data;
    BalanceNode left, right;

    BalanceNode(int data) {
        this.data = data;
    }
}

public class BalancedTree {

    static int height(BalanceNode root) {
        if (root == null) return 0;

        int left = height(root.left);
        int right = height(root.right);

        if (left == -1 || right == -1)
            return -1;

        if (Math.abs(left - right) > 1)
            return -1;

        return Math.max(left, right) + 1;
    }

    public static void main(String[] args) {

        BalanceNode root = new BalanceNode(1);
        root.left = new BalanceNode(2);
        root.right = new BalanceNode(3);
        root.left.left = new BalanceNode(4);
        root.left.right = new BalanceNode(5);

        if (height(root) == -1)
            System.out.println(false);
        else
            System.out.println(true);
    }
}
