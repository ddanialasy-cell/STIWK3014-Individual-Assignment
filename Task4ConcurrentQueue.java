import java.util.concurrent.ConcurrentLinkedQueue;

public class Task4ConcurrentQueue {
    public static void main(String[] args) {
        System.out.println("=== Task 4 - Processing the registration queue ===");
        ConcurrentLinkedQueue<String> requests = new ConcurrentLinkedQueue<>();
        requests.offer("S52's request for CS103");
        requests.offer("S53's request for CS101");
        requests.offer("S54's request for CS105");

        System.out.println("First in line is " + requests.peek() + ".");

        // poll() removes the oldest request and returns null when the queue is empty.
        String request;
        while ((request = requests.poll()) != null) {
            System.out.println("Processing " + request + ".");
        }
        System.out.println(requests.isEmpty()
            ? "All requests have been processed. The queue is empty."
            : "There are still requests waiting in the queue.");
    }
}
