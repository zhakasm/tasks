import java.util.*;

public class UniqueAnimals {
    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>(Arrays.asList(
                "Cat", "Dog", "Cat", "Bird"
        ));

        Set<String> unique = new LinkedHashSet<>(animals);
        animals = new ArrayList<>(unique);
        System.out.println(animals);
    }
}
