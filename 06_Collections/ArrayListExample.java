import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        int count = sc.nextInt();
        for (int i = 0; i < count; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.println("Elements: " + numbers);
        System.out.println("Size: " + numbers.size());

        if (!numbers.isEmpty()) {
            System.out.println("First element: " + numbers.get(0));
        }
        sc.close();
    }
}
