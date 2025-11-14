package Practice.Queue;

public class Main {
    public static void main(String[] args) {
        CustomQueue queues = new CustomQueue(5);
        queues.insert(5);
        queues.insert(6);
        queues.insert(9);
        queues.insert(12);
        queues.insert(67);

        queues.display();
        
    }
}
