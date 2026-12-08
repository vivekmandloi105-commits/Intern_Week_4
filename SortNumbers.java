import java.util.ArrayList;
import java.util.Collections;

public class SortNumbers {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(42);
        numbers.add(12);
        numbers.add(89);
        numbers.add(5);
        numbers.add(27);

        System.out.println("Original list: " + numbers);

        // Sort in ascending order
        Collections.sort(numbers);
        System.out.println("Ascending order: " + numbers);

        // Sort in descending order
        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("Descending order: " + numbers);
    }
}
