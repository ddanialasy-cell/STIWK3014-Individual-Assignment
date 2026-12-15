import java.util.concurrent.CopyOnWriteArraySet;

public class Task2ConcurrentSet {
    private static final String[] COURSE_CODES = {
        "CS101", "CS102", "CS103", "CS104", "CS105"
    };

    public static void main(String[] args) {
        System.out.println("=== Task 2 - Unique course codes ===");
        CopyOnWriteArraySet<String> uniqueCourses = new CopyOnWriteArraySet<>();

        for (String course : COURSE_CODES) {
            uniqueCourses.add(course);
        }

        // add() returns false when the course code is already in the set.
        String[] duplicateCourses = {"CS101", "CS104"};
        for (String course : duplicateCourses) {
            if (!uniqueCourses.add(course)) {
                System.out.println(course + " is already in the set, so it was skipped.");
            }
        }
        System.out.println("The set has " + uniqueCourses.size() + " unique course codes.");
        System.out.println(uniqueCourses);
        System.out.println(uniqueCourses.contains("CS103")
            ? "CS103 is in the set."
            : "CS103 is missing from the set.");
        System.out.println(uniqueCourses.remove("CS105")
            ? "CS105 was removed from the set."
            : "There was no CS105 to remove.");
        System.out.println("There are " + uniqueCourses.size() + " course codes left.");
        System.out.println(uniqueCourses);
    }
}
