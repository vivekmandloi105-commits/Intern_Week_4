import java.util.HashMap;
import java.util.Map;

public class StudentRollMap {
    public static void main(String[] args) {
        HashMap<Integer, String> studentMap = new HashMap<>();

        // Adding roll numbers (keys) and student names (values)
        studentMap.put(101, "Aarav");
        studentMap.put(102, "Diya");
        studentMap.put(103, "Rohan");
        studentMap.put(104, "Meera");

        // Printing all entries
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println("Roll No: " + entry.getKey() + " -> Name: " + entry.getValue());
        }

        // Looking up a student by roll number
        System.out.println("\nStudent with Roll No 102: " + studentMap.get(102));
    }
}
