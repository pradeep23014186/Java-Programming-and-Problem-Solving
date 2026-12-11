import java.util.Arrays;
import java.util.Scanner;

public class AnagramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String first = sc.nextLine().replaceAll("\\s+", "").toLowerCase();
        String second = sc.nextLine().replaceAll("\\s+", "").toLowerCase();

        char[] a = first.toCharArray();
        char[] b = second.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);

        System.out.println(Arrays.equals(a, b) ? "Anagrams" : "Not anagrams");
        sc.close();
    }
}
