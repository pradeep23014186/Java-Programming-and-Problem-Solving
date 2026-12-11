import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        boolean foundSecond = false;

        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();
            if (value > largest) {
                second = largest;
                largest = value;
                if (i > 0) {
                    foundSecond = true;
                }
            } else if (value < largest && (!foundSecond || value > second)) {
                second = value;
                foundSecond = true;
            }
        }

        if (foundSecond) {
            System.out.println("Second largest distinct value: " + second);
        } else {
            System.out.println("Second largest distinct value does not exist");
        }
        sc.close();
    }
}
