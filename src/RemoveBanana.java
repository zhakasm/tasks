import java.util.*;

public class RemoveBanana {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>(Arrays.asList(
                "Apple", "Banana", "Orange", "Banana"
        ));

        fruits.removeIf(fruit -> fruit.equals("Banana"));
        System.out.println(fruits);
    }
}
