package Queue;

public class Main {
    public static void main(String[] args) {
       CircularQueue queue = new CircularQueue(5);

       queue.insert(34);
       queue.insert(35);
       queue.insert(56);
       queue.insert(67);
       queue.insert(12);
    //    queue.display();
    //    System.out.println(queue.remove());


       queue.display();
    }
}
