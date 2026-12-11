import java.util.Scanner;

public class PalindromeString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String value = input.replaceAll("\\s+", "").toLowerCase();

        int left = 0;
        int right = value.length() - 1;
        boolean palindrome = true;

        while (left < right) {
            if (value.charAt(left) != value.charAt(right)) {
                palindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println(palindrome ? "Palindrome" : "Not a palindrome");
        sc.close();
    }
}
