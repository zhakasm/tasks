import java.util.*;

public class SecondLongestMovie {
    public static void main(String[] args) {
        ArrayList<String> movies = new ArrayList<>(Arrays.asList(
                "Up", "Avatar", "Interstellar", "Titanic"
        ));

        movies.sort((a, b) -> b.length() - a.length());
        System.out.println(movies.get(1));
    }
}
