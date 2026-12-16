package Main.java.Assignment_1;
import java.util.concurrent.ConcurrentLinkedQueue;

public class ConcurrentQueue {
    public static void main (String [] args){
        ConcurrentLinkedQueue<String> queue = new ConcurrentLinkedQueue<>();

        queue.offer("Req1");
        queue.offer("Req2");
        queue.offer("Req3");
        queue.offer("Req4");
        queue.offer("Req5");
        queue.offer("Req6");

        System.out.println("First request waiting to be processed: " + queue.peek() + "\n");
        String request;
        while((request = queue.poll()) != null){
            System.out.println("Processing " + request);
        }

        System.out.println(queue.isEmpty());

    }
}

