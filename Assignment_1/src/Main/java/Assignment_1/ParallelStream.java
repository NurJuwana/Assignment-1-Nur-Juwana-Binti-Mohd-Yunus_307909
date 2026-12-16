
package Main.java.Assignment_1;

import java.util.concurrent.ConcurrentHashMap;

public class ParallelStream {
    public static void main(String[] args) {

        ConcurrentHashMap<String, String> register = new ConcurrentHashMap<>();

        for (int i = 0; i < 50; i++) {

            if (i < 15) {
                register.put("Student" + i, "SC01");
            }
            else if (i < 40) {
                register.put("Student" + i, "SC20");
            }
            else if (i < 45) {
                register.put("Student" + i, "SC11");
            }
            else {
                register.put("Student" + i, "SC15");
            }
        }

        // Count registrations for one course
        long total = register.values()
                .parallelStream()
                .filter(course -> course.equals("SC01"))
                .count();

        System.out.println("Total SC01 registrations: " + total);

        // Count registrations for every course
        var totals = register.values().parallelStream()
                .collect(java.util.stream.Collectors.groupingByConcurrent(
                        course -> course,
                        java.util.stream.Collectors.counting()));

        System.out.println("Course registration totals: " + totals);

        // Identify the most popular course
        totals.entrySet().stream()
                .max(java.util.Map.Entry.<String, Long>comparingByValue()
                        .thenComparing(java.util.Map.Entry.comparingByKey()))
                .ifPresent(e -> System.out.println(
                        "Most Popular Course: " +
                                e.getKey() + " : " + e.getValue()));

        // Display thread names used during processing
        register.entrySet().parallelStream()
                .filter(n -> n.getValue() != null)
                .forEach(n -> {
                    System.out.println(Thread.currentThread().getName()
                            + " processing " + n);
                });
    }
}
