import java.util.*;

public class FindRose {
    public static void main(String[] args) {
        ArrayList<String> flowers = new ArrayList<>(Arrays.asList(
                "Lily", "Rose", "Tulip", "Rose"
        ));

        System.out.println("First index: " + flowers.indexOf("Rose"));
        System.out.println("Last index: " + flowers.lastIndexOf("Rose"));
    }
}
