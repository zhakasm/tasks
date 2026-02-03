import java.util.*;

public class EvenOddSplit {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(
                1, 2, 3, 4, 5, 6
        ));

        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();

        for (int n : numbers) {
            if (n % 2 == 0)
                even.add(n);
            else
                odd.add(n);
        }

        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }
}
