import java.util.*;

public class NestedArrayList {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> departments = new ArrayList<>();

        ArrayList<String> hr = new ArrayList<>(Arrays.asList("Alice", "Bob"));
        ArrayList<String> it = new ArrayList<>(Arrays.asList("Charlie", "David"));

        departments.add(hr);
        departments.add(it);

        for (ArrayList<String> dept : departments) {
            System.out.println(dept);
        }
    }
}
