package Main.java.Assignment_1;
import java.util.concurrent.CopyOnWriteArraySet;

public class ConcurrentSet {
    public static void main (String [] args) {
        CopyOnWriteArraySet<String> set = new CopyOnWriteArraySet<>();

        // Add courses
        set.add("CS50");
        set.add("CS51");
        set.add("CS52");
        set.add("CS53");
        set.add("CS50");;

        // Display uniq4ue course code
        System.out.println("Course code added : " + set);

        // Display courses code that are unique and return false if duplicate
        System.out.println("Duplicate courses code: " + set.add("CS52"));

        // Check whether a course code exists or not
        System.out.println("Is CS12 exists?: " + set.contains("CS53"));

        // Remove one course code
        System.out.println("Course Code removed: " + set.remove("CS50"));

        // Display number of unik elements
        System.out.println("Unique corse code: " + set.size());
    }
}









