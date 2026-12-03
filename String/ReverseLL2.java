
class ReverseLL2 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        int left = 2;
        int right = 4;

        Node dummy = new Node(0);
        dummy.next = head;

        Node prev = dummy;

        // Move prev before left position
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        Node curr = prev.next;

        // Reverse selected part
        for (int i = 0; i < right - left; i++) {

            Node next = curr.next;

            curr.next = next.next;
            next.next = prev.next;
            prev.next = next;
        }

        head = dummy.next;

        // Print linked list
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}
