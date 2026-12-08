import java.util.ArrayList;

public class StudentNames {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();

        students.add("Aarav");
        students.add("Diya");
        students.add("Rohan");
        students.add("Meera");

        for (String name : students) {
            System.out.println(name);
        }
    }
}
