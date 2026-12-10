
import java.util.*;

class MorrisNode {
    int data;
    MorrisNode left, right;

    MorrisNode(int data) {
        this.data = data;
    }
}

public class InorderMorris {
    public static void main(String[] args) {

        MorrisNode root = new MorrisNode(1);
        root.left = new MorrisNode(2);
        root.right = new MorrisNode(3);
        root.left.left = new MorrisNode(4);
        root.left.right = new MorrisNode(5);

        MorrisNode curr = root;
        ArrayList<Integer> ans = new ArrayList<>();

        while (curr != null) {

            if (curr.left == null) {
                ans.add(curr.data);
                curr = curr.right;
            } else {
                MorrisNode temp = curr.left;

                while (temp.right != null && temp.right != curr)
                    temp = temp.right;

                if (temp.right == null) {
                    temp.right = curr;
                    curr = curr.left;
                } else {
                    temp.right = null;
                    ans.add(curr.data);
                    curr = curr.right;
                }
            }
        }

        System.out.println(ans);
    }
}
