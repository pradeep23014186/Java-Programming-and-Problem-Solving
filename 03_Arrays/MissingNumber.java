import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // Array contains values from 1 to n, with one missing.
        long expectedSum = (long) n * (n + 1) / 2;
        long actualSum = 0;

        for (int i = 0; i < n - 1; i++) {
            actualSum += sc.nextInt();
        }

        System.out.println("Missing number: " + (expectedSum - actualSum));
        sc.close();
    }
}
