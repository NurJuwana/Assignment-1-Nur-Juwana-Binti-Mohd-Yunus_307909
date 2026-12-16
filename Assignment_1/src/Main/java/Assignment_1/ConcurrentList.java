package Main.java.Assignment_1;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ConcurrentList {
    public static void main (String[] args){
        List<String> course = new CopyOnWriteArrayList<>();

        for (int i = 0; i < 50; i++) {
            course.add("CS" + (01 + i));
        }

        // Display all reg courses
        System.out.println("All Registration Course:\n" + course);
        // Display total reg request
        System.out.println("Total registration request: " + course.size());
        // check whether a specific course exists or not
        System.out.println("Is course CS40 exist in the list?: " + course.contains("CS40"));
        // retrieve reg record at index 10
        System.out.println("Display the course at index 10: " + course.get(10));
    }
}




