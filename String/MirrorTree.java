
class MirrorNode {
    int data;
    MirrorNode left, right;

    MirrorNode(int data) {
        this.data = data;
    }
}

public class MirrorTree {

    static boolean isMirror(MirrorNode a, MirrorNode b) {

        if (a == null && b == null) {
            return true;
        }

        if (a == null || b == null) {
            return false;
        }

        if (a.data != b.data) {
            return false;
        }

        return isMirror(a.left, b.right) &&
               isMirror(a.right, b.left);
    }

    public static void main(String[] args) {

        MirrorNode root = new MirrorNode(1);

        root.left = new MirrorNode(2);
        root.right = new MirrorNode(2);

        root.left.left = new MirrorNode(3);
        root.right.right = new MirrorNode(3);

        System.out.println(isMirror(root.left, root.right));
    }
}