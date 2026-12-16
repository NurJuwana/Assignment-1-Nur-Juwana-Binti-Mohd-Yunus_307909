package Main.java.Assignment_1;
import java.util.concurrent.ConcurrentHashMap;
public class ConcurrentMap {
    public static void main (String [] args){
        ConcurrentHashMap<String, String> map = new ConcurrentHashMap<>();
        for (int i = 0; i < 50; i++) {

            if (i < 15) {
                map.put("Student" + i, "SC01");
            }
            else if (i < 40) {
                map.put("Student" + i, "SC20");
            }
            else if (i < 45) {
                map.put("Student" + i, "SC11");
            }
            else {
                map.put("Student" + i, "SC15");
            }
        }

        // Retrieve specific student registered course
        System.out.println(map.get("Student2"));

        // Update the student course
        System.out.println("Update course:" + map.replace("Student20" , "SC44"));

        // Check if studentID exists or not
        System.out.println("StudentID:" + map.containsKey("Student13"));

        // Remove 1 student reg
        System.out.println("Remove student registration: " + map.remove("Student15"));

        // Display all student reg
        System.out.println("All Registration:\n" + map);
    }
}


