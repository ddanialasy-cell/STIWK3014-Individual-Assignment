import java.util.concurrent.ConcurrentHashMap;

public class Task3ConcurrentMap {
    // Start with 51 registrations so 50 remain after one is removed.
    private static final int SAMPLE_REGISTRATIONS = 51;
    static final String[] COURSE_CODES = {
        "CS101", "CS102", "CS103", "CS104", "CS105"
    };

    public static void main(String[] args) {
        prepareRegistrations(true);
    }

    // Task 5 calls this method with false to use the same data without repeating the demo output.
    static ConcurrentHashMap<String, String> prepareRegistrations(boolean showOutput) {
        ConcurrentHashMap<String, String> registrations = new ConcurrentHashMap<>();

        // Each student ID maps to one course code.
        for (int index = 0; index < SAMPLE_REGISTRATIONS; index++) {
            String studentId = "S" + (index + 1);
            String course = COURSE_CODES[index % COURSE_CODES.length];
            registrations.put(studentId, course);
        }

        int initialCount = registrations.size();
        String originalCourse = registrations.get("S2");
        registrations.replace("S2", "CS101");
        String removedCourse = registrations.remove("S51");

        if (showOutput) {
            System.out.println("=== Task 3 - Student registrations ===");
            System.out.println("The system started with " + initialCount + " registrations.");
            System.out.println("S2's course changed from " + originalCourse
                + " to " + registrations.get("S2") + ".");
            System.out.println(registrations.containsKey("S2")
                ? "S2 still has a registration."
                : "No registration was found for S2.");
            System.out.println(registrations.containsKey("S51")
                ? "S51's registration is still active."
                : "S51's registration for " + removedCourse + " was removed.");

            System.out.println("Here are the " + registrations.size() + " remaining registrations.");
            for (String studentId : registrations.keySet()) {
                System.out.println(studentId + " is registered for " + registrations.get(studentId) + ".");
            }
        }

        return registrations;
    }
}
