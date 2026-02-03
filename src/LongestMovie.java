import java.util.*;

public class LongestMovie {
    public static void main(String[] args) {
        ArrayList<String> movies = new ArrayList<>(Arrays.asList(
                "Avatar", "Interstellar", "Up", "The Dark Knight"
        ));

        String longest = movies.get(0);
        for (String movie : movies) {
            if (movie.length() > longest.length()) {
                longest = movie;
            }
        }
        System.out.println(longest);
    }
}
