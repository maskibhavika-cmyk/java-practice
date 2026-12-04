
class RotateList {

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

        int k = 2;

        if (head == null || head.next == null) {
            // Nothing to rotate
        } else {

            Node temp = head;
            int count = 1;

            // Find length and last node
            while (temp.next != null) {
                temp = temp.next;
                count++;
            }

            k = k % count;

            if (k != 0) {

                // Make linked list circular
                temp.next = head;

                int steps = count - k;

                Node curr = head;

                // Find new last node
                for (int i = 1; i < steps; i++) {
                    curr = curr.next;
                }

                // Set new head
                head = curr.next;

                // Break the circle
                curr.next = null;
            }
        }

        // Print linked list
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}
