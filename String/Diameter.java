
class DiameterNode {
    int data;
    DiameterNode left, right;

    DiameterNode(int data) {
        this.data = data;
    }
}

public class Diameter {
    static int diameter = 0;

    static int height(DiameterNode root) {
        if (root == null) {
            return 0;
        }

        int left = height(root.left);
        int right = height(root.right);

        diameter = Math.max(diameter, left + right);

        return 1 + Math.max(left, right);
    }

    public static void main(String[] args) {
        DiameterNode root = new DiameterNode(1);
        root.left = new DiameterNode(2);
        root.right = new DiameterNode(3);
        root.left.left = new DiameterNode(4);
        root.right.right = new DiameterNode(5);

        height(root);

        System.out.println("Diameter = " + diameter);
    }
}
