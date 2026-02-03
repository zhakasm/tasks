import java.util.*;

public class RemoveEvenLength {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>(Arrays.asList(
                "Anna", "Bob", "Charlie", "Dave"
        ));

        names.removeIf(name -> name.length() % 2 == 0);
        System.out.println(names);
    }
}
