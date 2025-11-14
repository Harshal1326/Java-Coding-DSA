// package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        LL list = new LL();

        list.insertionFirst(3);
        list.insertionFirst(2);
        list.insertionFirst(8);
        list.insertionFirst(17);
        list.insertLast(23);
        list.insert(100, 4);
        list.display();
        System.out.println(list.deleteFirst());
        list.display();
        System.out.println(list.deleteLast());
        list.display();
        System.out.println(list.delete(3));
        list.display();

        System.out.println(list.find(8));
    }
}
