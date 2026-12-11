import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double first = sc.nextDouble();
        char operator = sc.next().charAt(0);
        double second = sc.nextDouble();

        switch (operator) {
            case '+': System.out.println(first + second); break;
            case '-': System.out.println(first - second); break;
            case '*': System.out.println(first * second); break;
            case '/':
                if (second == 0) {
                    System.out.println("Cannot divide by zero");
                } else {
                    System.out.println(first / second);
                }
                break;
            default: System.out.println("Invalid operator");
        }
        sc.close();
    }
}
