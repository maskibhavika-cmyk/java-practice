public class Flatten {
    


    static class Node {
        int data;
        Node next;
        Node bottom;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {

        Node head = new Node(5);
        head.next = new Node(10);
        head.next.next = new Node(19);
        head.next.next.next = new Node(28);

        head.bottom = new Node(7);
        head.bottom.bottom = new Node(8);
        head.bottom.bottom.bottom = new Node(30);

        head.next.bottom = new Node(20);

        head.next.next.bottom = new Node(22);
        head.next.next.bottom.bottom = new Node(50);

        head.next.next.next.bottom = new Node(35);
        head.next.next.next.bottom.bottom = new Node(40);
        head.next.next.next.bottom.bottom.bottom = new Node(45);

        // Collect all nodes in array
        java.util.ArrayList<Integer> list =
            new java.util.ArrayList<>();

        Node temp = head;

        while (temp != null) {
            Node down = temp;

            while (down != null) {
                list.add(down.data);
                down = down.bottom;
            }

            temp = temp.next;
        }

        // Sort all values
        java.util.Collections.sort(list);

        // Print flattened list
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " -> ");
        }

        System.out.println("null");
    }
}


