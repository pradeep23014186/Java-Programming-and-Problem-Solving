import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveDuplicatesUsingSet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> values = new LinkedHashSet<>();

        for (int i = 0; i < n; i++) {
            values.add(sc.nextInt());
        }

        System.out.println(values);
        sc.close();
    }
}
