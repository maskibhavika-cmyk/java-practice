
class IdenticalNode {
    int data;
    IdenticalNode left, right;

    IdenticalNode(int data) {
        this.data = data;
    }
}

public class IdenticalTree {

    static boolean isIdentical(IdenticalNode a, IdenticalNode b) {

        if (a == null && b == null) {
            return true;
        }

        if (a == null || b == null) {
            return false;
        }

        if (a.data != b.data) {
            return false;
        }

        return isIdentical(a.left, b.left) &&
               isIdentical(a.right, b.right);
    }

    public static void main(String[] args) {

        IdenticalNode root1 = new IdenticalNode(1);
        root1.left = new IdenticalNode(2);
        root1.right = new IdenticalNode(3);

        IdenticalNode root2 = new IdenticalNode(1);
        root2.left = new IdenticalNode(2);
        root2.right = new IdenticalNode(3);

        System.out.println(isIdentical(root1, root2));
    }
}
