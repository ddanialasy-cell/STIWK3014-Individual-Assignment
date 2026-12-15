import java.util.concurrent.CopyOnWriteArrayList;

public class Task1ConcurrentList {
    private static final int SAMPLE_REGISTRATIONS = 51;
    private static final String[] COURSE_CODES = {
        "CS101", "CS102", "CS103", "CS104", "CS105"
    };

    public static void main(String[] args) {
        System.out.println("=== Task 1 - Registration requests ===");
        CopyOnWriteArrayList<String> requests = new CopyOnWriteArrayList<>();

        // Store one course code per registration request in arrival order.
        for (int index = 0; index < SAMPLE_REGISTRATIONS; index++) {
            requests.add(COURSE_CODES[index % COURSE_CODES.length]);
        }

        int requestNumber = 1;
        for (String course : requests) {
            System.out.println("Request " + requestNumber + " is for " + course + ".");
            requestNumber++;
        }

        System.out.println("There are " + requests.size() + " registration requests in total.");
        System.out.println(requests.contains("CS103")
            ? "CS103 has at least one registration request."
            : "There are no registration requests for CS103.");
        // Index 10 refers to the 11th request.
        System.out.println("The 11th request (index 10) is for " + requests.get(10) + ".");
    }
}
