import java.util.*;

public class RemoveNulls {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>(Arrays.asList(
                "Alice", null, "Bob", null, "Charlie"
        ));

        students.removeIf(Objects::isNull);
        System.out.println(students);
    }
}
