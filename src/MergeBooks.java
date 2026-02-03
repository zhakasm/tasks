import java.util.*;

public class MergeBooks {
    public static void main(String[] args) {
        ArrayList<String> books1 = new ArrayList<>(Arrays.asList("Java", "Python", "C++"));
        ArrayList<String> books2 = new ArrayList<>(Arrays.asList("Python", "JavaScript", "Java"));

        Set<String> uniqueBooks = new HashSet<>();
        uniqueBooks.addAll(books1);
        uniqueBooks.addAll(books2);

        ArrayList<String> result = new ArrayList<>(uniqueBooks);
        System.out.println(result);
    }
}
