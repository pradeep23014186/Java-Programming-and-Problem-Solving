import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int value = Math.abs(number);
        int reversed = 0;

        while (value > 0) {
            int digit = value % 10;
            reversed = reversed * 10 + digit;
            value /= 10;
        }

        System.out.println(number < 0 ? -reversed : reversed);
        sc.close();
    }
}
