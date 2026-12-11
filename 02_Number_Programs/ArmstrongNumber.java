import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int original = number;
        int digits = String.valueOf(Math.abs(number)).length();
        int sum = 0;
        int value = Math.abs(number);

        while (value > 0) {
            int digit = value % 10;
            sum += (int) Math.pow(digit, digits);
            value /= 10;
        }

        if (original == 0) {
            sum = 0;
        }

        System.out.println(original >= 0 && sum == original
                ? "Armstrong number" : "Not an Armstrong number");
        sc.close();
    }
}
