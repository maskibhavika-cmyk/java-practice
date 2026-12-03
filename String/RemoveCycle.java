

class RemoveCycle {
    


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

        // Creating cycle: 5 points to 3
        head.next.next.next.next.next = head.next.next;

        Node slow = head;
        Node fast = head;

        // Detect cycle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                break;
            }
        }

        // Check whether cycle exists
        if (fast == null || fast.next == null) {
            System.out.println("No Cycle");
        } else {

            slow = head;

            // Find starting point of cycle
            while (slow != fast) {
                slow = slow.next;
                fast = fast.next;
            }

            // Find last node of cycle
            Node temp = slow;

            while (temp.next != slow) {
                temp = temp.next;
            }

            // Remove cycle
            temp.next = null;
        }

        // Print Linked List
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}


