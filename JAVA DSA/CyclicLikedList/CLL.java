package CyclicLikedList;

public class CLL {
    private Node head;
    private Node tail;

    public CLL() {  // ✅ Fixed constructor name
        this.head = null;
        this.tail = null;
    }

    // ✅ Insert node into circular list
    public void insert(int val) {
        Node node = new Node(val);
        if (head == null) {
            head = node;
            tail = node;
            node.next = head;  // Point to itself
        } else {
            tail.next = node;
            node.next = head;
            tail = node;
        }
    }

    // ✅ Display circular list
    public void display() {
        if (head != null) {
            Node node = head;
            do {
                System.out.print(node.val + " -> ");
                node = node.next;
            } while (node != head);
            System.out.println("(back to HEAD)");
        }
    }

    // ✅ Inner class Node
    private class Node {
        int val;
        Node next;

        public Node(int val) {
            this.val = val;
        }
    }
}