import java.util.Scanner;

public class FactorialRecursion {
    static long factorial(int number) {
        if (number <= 1) {
            return 1;
        }
        return number * factorial(number - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if (number < 0 || number > 20) {
            System.out.println("Enter a number between 0 and 20");
        } else {
            System.out.println(factorial(number));
        }
        sc.close();
    }
}
