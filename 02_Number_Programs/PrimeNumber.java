import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        boolean isPrime = number >= 2;

        for (int i = 2; i <= number / i && isPrime; i++) {
            if (number % i == 0) {
                isPrime = false;
            }
        }

        System.out.println(isPrime ? "Prime" : "Not a prime number");
        sc.close();
    }
}
