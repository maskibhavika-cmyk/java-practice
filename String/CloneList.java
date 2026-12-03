
class CloneList {

    static class Node {
        int data;
        Node next;
        Node random;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {

        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);

        head.random = head.next.next;
        head.next.random = head;
        head.next.next.random = head.next;

        // Step 1: Create copy nodes
        Node temp = head;

        while (temp != null) {

            Node copy = new Node(temp.data);

            copy.next = temp.next;
            temp.next = copy;

            temp = copy.next;
        }

        // Step 2: Connect random pointers
        temp = head;

        while (temp != null) {

            if (temp.random != null) {
                temp.next.random = temp.random.next;
            }

            temp = temp.next.next;
        }

        // Step 3: Separate original and copied list
        Node original = head;
        Node cloneHead = head.next;
        Node copy = cloneHead;

        while (original != null) {

            original.next = copy.next;
            original = original.next;

            if (original != null) {
                copy.next = original.next;
                copy = copy.next;
            }
        }

        // Print copied list
        copy = cloneHead;

        while (copy != null) {
            System.out.println(copy.data);
            copy = copy.next;
        }
    }
}
