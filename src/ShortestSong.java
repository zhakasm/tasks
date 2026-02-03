import java.util.*;

public class ShortestSong {
    public static void main(String[] args) {
        ArrayList<String> songs = new ArrayList<>(Arrays.asList(
                "Hello", "Sky", "Yesterday", "Go"
        ));

        String shortest = songs.get(0);
        for (String song : songs) {
            if (song.length() < shortest.length()) {
                shortest = song;
            }
        }
        System.out.println(shortest);
    }
}
