import java.util.Scanner;

public class array3 {

    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int[] arr1 = new int[n * (n + 1) / 2];
        int m = arr1.length;
        int ts = 0;
        int sum = 0;
        int l = 0;

        // Take input from user

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.print("Subarrays ");
        System.out.println();

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {

                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k]);
                    sum = sum + arr[k];

                }
                System.out.println();
                arr1[l++] = sum;
                sum = 0;
                ts++;

            }
        }

        System.out.println("total subarays=" + ts);
        System.out.print("sum subarays=");

        for (int i = 0; i < m; i++) {
            System.out.print(arr1[i] + " ");
        }
        System.out.println();

        int max = 0;
        for (int i = 0; i < m; i++) {
            if (arr1[i] > arr1[max]) {
                arr1[max] = arr1[i];
            }
        }
        System.out.println("max sum subarays=" + arr1[max]);

        sc.close();
    }
}
