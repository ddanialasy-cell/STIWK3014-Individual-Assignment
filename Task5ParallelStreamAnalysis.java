import java.util.concurrent.ConcurrentHashMap;

public class Task5ParallelStreamAnalysis {
    public static void main(String[] args) {
        // Use the records from Task 3 after the update and removal.
        ConcurrentHashMap<String, String> registrations =
            Task3ConcurrentMap.prepareRegistrations(false);

        System.out.println("=== Task 5 - Course popularity ===");
        registrations.values().parallelStream().forEach(course ->
            System.out.println(Thread.currentThread().getName()
                + " is processing a registration for " + course + ".")
        );

        String mostPopularCourses = "";
        long highestCount = 0;
        System.out.println("Student totals by course");
        for (String courseCode : Task3ConcurrentMap.COURSE_CODES) {
            long studentCount = registrations.values().parallelStream()
                .filter(course -> course.equals(courseCode))
                .count();
            System.out.println(courseCode + " has " + studentCount + " registered students.");

            if (studentCount > highestCount) {
                highestCount = studentCount;
                mostPopularCourses = courseCode;
            } else if (studentCount == highestCount && studentCount > 0) {
                // Keep both course codes if they share the highest count.
                mostPopularCourses = mostPopularCourses + ", " + courseCode;
            }
        }
        System.out.println("The highest enrolment goes to " + mostPopularCourses
            + ", with " + highestCount + " students.");
    }
}
