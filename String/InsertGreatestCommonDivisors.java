
public class InsertGreatestCommonDivisors {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode insertGreatestCommonDivisors(ListNode head) {

        ListNode curr = head;

        while (curr.next != null) {

            int a = curr.val;
            int b = curr.next.val;

            int x = a;
            int y = b;

            while (y != 0) {
                int temp = y;
                y = x % y;
                x = temp;
            }

            ListNode newNode = new ListNode(x);

            newNode.next = curr.next;
            curr.next = newNode;

            curr = newNode.next;
        }

        return head;
    }

    public static void main(String[] args) {

        ListNode head = new ListNode(18);
        head.next = new ListNode(6);
        head.next.next = new ListNode(10);
        head.next.next.next = new ListNode(3);

        head = insertGreatestCommonDivisors(head);

        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
    }
}
