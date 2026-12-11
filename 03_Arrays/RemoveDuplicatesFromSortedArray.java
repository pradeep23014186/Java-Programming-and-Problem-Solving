import java.util.Arrays;
import java.util.Scanner;

public class RemoveDuplicatesFromSortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if (n == 0) {
            System.out.println("[]");
            sc.close();
            return;
        }

        int uniqueCount = 1;
        for (int i = 1; i < n; i++) {
            if (arr[i] != arr[uniqueCount - 1]) {
                arr[uniqueCount] = arr[i];
                uniqueCount++;
            }
        }

        System.out.println(Arrays.toString(Arrays.copyOf(arr, uniqueCount)));
        sc.close();
    }
}
