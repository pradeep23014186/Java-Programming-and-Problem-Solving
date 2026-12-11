import java.util.Arrays;
import java.util.Scanner;

public class MoveZerosToEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int insertPosition = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[insertPosition] = arr[i];
                insertPosition++;
            }
        }

        while (insertPosition < n) {
            arr[insertPosition] = 0;
            insertPosition++;
        }

        System.out.println(Arrays.toString(arr));
        sc.close();
    }
}
