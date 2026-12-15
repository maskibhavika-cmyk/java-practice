
class TreeNode {
    int data;
    TreeNode left, right;

    TreeNode(int data) {
        this.data = data;
        left = right = null;
    }
}

public class TransformToSumTree {

    static int toSumTree(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int oldValue = root.data;

        int leftSum = toSumTree(root.left);
        int rightSum = toSumTree(root.right);

        root.data = leftSum + rightSum;

        return oldValue + root.data;
    }

    static void printTree(TreeNode root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        printTree(root.left);
        printTree(root.right);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(-2);
        root.right = new TreeNode(6);

        root.left.left = new TreeNode(8);
        root.left.right = new TreeNode(-4);

        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(5);

        toSumTree(root);

        System.out.println("Sum Tree:");
        printTree(root);
    }
}
