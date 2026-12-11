import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = sc.nextInt();
        long first = 0;
        long second = 1;

        for (int i = 0; i < count; i++) {
            System.out.print(first);
            if (i < count - 1) {
                System.out.print(" ");
            }
            long next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
        sc.close();
    }
}
