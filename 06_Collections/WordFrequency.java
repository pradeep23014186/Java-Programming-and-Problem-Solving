import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class WordFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine().toLowerCase().trim();
        Map<String, Integer> frequency = new HashMap<>();

        if (!sentence.isEmpty()) {
            String[] words = sentence.split("\\s+");
            for (String word : words) {
                frequency.put(word, frequency.getOrDefault(word, 0) + 1);
            }
        }

        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        sc.close();
    }
}
