import java.util.*;

public class CitiesToArray {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>(Arrays.asList(
                "Paris", "London", "Tokyo"
        ));

        String[] cityArray = cities.toArray(new String[0]);
        System.out.println(Arrays.toString(cityArray));
    }
}
