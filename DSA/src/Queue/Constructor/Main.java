package Queue.Constructor;

public class Main {

    public static void main(String[] args){
        Queue queue = new Queue(4);
        queue.getFirst();
        queue.getLast();
        queue.getLength();
        queue.printQueue();
    }
}
