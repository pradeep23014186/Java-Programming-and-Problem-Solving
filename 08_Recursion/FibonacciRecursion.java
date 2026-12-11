import java.util.Scanner;

public class FibonacciRecursion {
    static long fibonacci(int number) {
        if (number <= 1) {
            return number;
        }
        return fibonacci(number - 1) + fibonacci(number - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if (number < 0 || number > 40) {
            System.out.println("Enter a number between 0 and 40");
        } else {
            System.out.println(fibonacci(number));
        }
        sc.close();
    }
}
