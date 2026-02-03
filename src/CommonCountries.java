import java.util.*;

public class CommonCountries {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>(Arrays.asList(
                "USA", "France", "India", "Japan"
        ));
        ArrayList<String> list2 = new ArrayList<>(Arrays.asList(
                "Germany", "India", "Japan", "Brazil"
        ));

        ArrayList<String> common = new ArrayList<>(list1);
        common.retainAll(list2);

        System.out.println(common);
    }
}
