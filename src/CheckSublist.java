import java.util.*;

public class CheckSublist {
    public static void main(String[] args) {
        ArrayList<String> sports = new ArrayList<>(Arrays.asList(
                "Football", "Tennis", "Cricket", "Basketball"
        ));
        ArrayList<String> check = new ArrayList<>(Arrays.asList(
                "Football", "Tennis"
        ));

        System.out.println(sports.containsAll(check));
    }
}
