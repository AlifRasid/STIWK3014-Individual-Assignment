import java.util.*;
import java.util.concurrent.*;

public class UniversityCourseRegistrationSystem {

    public static void main(String[] args) {
        String[] courses = {
                "STIWK3014", // Real-Time Programming
                "STIDK2114", // IT Project Management
                "STIZK3993", // Final Year Project 1
                "STIW2044",  // Mobile Programming
                "STIJ2024",  // Basic Networking
                "STID3014"   // Database System & Information Retrieval
        };

        // =====================================================================
        // TASK 1: Concurrent List (CopyOnWriteArrayList)
        // =====================================================================
        System.out.println("=========================================");
        System.out.println("TASK 1: Concurrent List (CopyOnWriteArrayList)");
        System.out.println("=========================================");

        CopyOnWriteArrayList<String> registrationList = new CopyOnWriteArrayList<>();

        // 1. Add at least 50 course registration records
        for (int i = 1; i <= 55; i++) {
            String studentId = String.format("S%04d", 290000 + i);
            String courseCode = courses[i % courses.length];
            registrationList.add(studentId + " - " + courseCode);
        }

        // 2. Display all registration records
        System.out.println("All Registration Records:");
        for (String record : registrationList) {
            System.out.println("  " + record);
        }

        // 3. Display the total number of registration requests
        System.out.println("\nTotal Registration Requests: " + registrationList.size());

        // 4. Check whether a specific course/record exists in the list
        String targetRecord = "S290010 - STIJ2024";
        boolean existsInList = registrationList.contains(targetRecord);
        System.out.println("Contains '" + targetRecord + "'? " + existsInList);

        // 5. Retrieve and display the registration record at index position 10
        System.out.println("Record at index 10: " + registrationList.get(10));


        // =====================================================================
        // TASK 2: Concurrent Set (ConcurrentHashMap.newKeySet())
        // =====================================================================
        System.out.println("\n=========================================");
        System.out.println("TASK 2: Concurrent Set");
        System.out.println("=========================================");

        Set<String> courseCodeSet = ConcurrentHashMap.newKeySet();

        // 1. Add course codes into the Set
        for (String c : courses) {
            courseCodeSet.add(c);
        }

        // 2. Attempt to add duplicate course codes
        boolean addedDup1 = courseCodeSet.add("STIWK3014");
        boolean addedDup2 = courseCodeSet.add("STIDK2114");
        System.out.println("Attempt to add duplicate 'STIWK3014': " + addedDup1);
        System.out.println("Attempt to add duplicate 'STIDK2114': " + addedDup2);

        // 3. Display all unique course codes & size
        System.out.println("Unique Course Codes (" + courseCodeSet.size() + "): " + courseCodeSet);

        // 4. Check whether a course code exists
        System.out.println("Does 'STIZK3993' exist? " + courseCodeSet.contains("STIZK3993"));

        // 5. Remove one course code
        boolean removed = courseCodeSet.remove("STID3014");
        System.out.println("Removed 'STID3014': " + removed);
        System.out.println("Updated Course Codes (" + courseCodeSet.size() + "): " + courseCodeSet);


        // =====================================================================
        // TASK 3: Concurrent Map (ConcurrentHashMap)
        // =====================================================================
        System.out.println("\n=========================================");
        System.out.println("TASK 3: Concurrent Map (ConcurrentHashMap)");
        System.out.println("=========================================");

        ConcurrentHashMap<String, String> studentCourseMap = new ConcurrentHashMap<>();

        // 1. Add at least 50 student-course records
        for (int i = 1; i <= 55; i++) {
            String studentId = String.format("S%04d", 290000 + i);
            // Weighted assignment so one course clearly emerges as most popular
            String courseCode = (i % 3 == 0) ? "STIWK3014" : courses[i % courses.length];
            studentCourseMap.put(studentId, courseCode);
        }

        // 2. Retrieve the course registered by a specific student
        String checkStudent = "S290005";
        System.out.println("Course registered by " + checkStudent + ": " + studentCourseMap.get(checkStudent));

        // 3. Update the course of a student
        studentCourseMap.replace(checkStudent, "STIZK3993");
        System.out.println("Updated course for " + checkStudent + ": " + studentCourseMap.get(checkStudent));

        // 4. Check whether a student ID exists
        System.out.println("Does student 'S290020' exist? " + studentCourseMap.containsKey("S290020"));

        // 5. Remove a student registration
        String removedCourse = studentCourseMap.remove("S290055");
        System.out.println("Removed 'S290055' (was enrolled in " + removedCourse + ")");

        // 6. Display all registrations
        System.out.println("\nAll Student-Course Registrations (Total: " + studentCourseMap.size() + "):");
        studentCourseMap.forEach((studentId, course) ->
                System.out.println("  Student ID: " + studentId + " -> Course: " + course)
        );


        // =====================================================================
        // TASK 4: Concurrent Queue (ConcurrentLinkedQueue)
        // =====================================================================
        System.out.println("\n=========================================");
        System.out.println("TASK 4: Concurrent Queue (ConcurrentLinkedQueue)");
        System.out.println("=========================================");

        ConcurrentLinkedQueue<String> requestQueue = new ConcurrentLinkedQueue<>();

        // 1. Add registration requests into the queue
        requestQueue.offer("REQ-001: S290001 ADD STIWK3014");
        requestQueue.offer("REQ-002: S290002 ADD STIDK2114");
        requestQueue.offer("REQ-003: S290003 DROP STIW2044");
        requestQueue.offer("REQ-004: S290004 UPDATE STIZK3993");
        requestQueue.offer("REQ-005: S290005 ADD STIJ2024");

        // 2. Display the first request waiting to be processed
        System.out.println("First request waiting (peek): " + requestQueue.peek());

        // 3 & 4. Process and remove requests one by one until the queue is empty
        System.out.println("Processing queue:");
        while (!requestQueue.isEmpty()) {
            String currentRequest = requestQueue.poll();
            System.out.println("  Processed & Removed -> " + currentRequest);
        }
        System.out.println("Queue empty? " + requestQueue.isEmpty());


        // =====================================================================
        // TASK 5: Parallel Stream Analysis
        // =====================================================================
        System.out.println("\n=========================================");
        System.out.println("TASK 5: Parallel Stream Analysis");
        System.out.println("=========================================");

        // Display thread names used during parallel processing
        System.out.println("Threads active during parallelStream() traversal:");
        Set<String> activeThreads = ConcurrentHashMap.newKeySet();
        studentCourseMap.entrySet().parallelStream().forEach(entry -> {
            activeThreads.add(Thread.currentThread().getName());
        });
        activeThreads.forEach(t -> System.out.println("  Thread: " + t));

        // Count the number of students registered for each course & find most popular
        System.out.println("\nEnrollment Count per Course:");
        String mostPopularCourse = null;
        long maxCount = -1;

        for (String course : courses) {
            long count = studentCourseMap.values()
                    .parallelStream()
                    .filter(c -> c.equals(course))
                    .count();

            System.out.println("  " + course + ": " + count + " students");

            if (count > maxCount) {
                maxCount = count;
                mostPopularCourse = course;
            }
        }

        System.out.println("\nMost Popular Course: " + mostPopularCourse + " (" + maxCount + " students)");
    }
}