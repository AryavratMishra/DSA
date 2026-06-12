import java.util.Scanner;

public class array4 {

    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        int sum = 0;
        int maxsum = 0;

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
                System.out.println(" sum=" + sum);
                if (sum > maxsum)
                    maxsum = sum;
                sum = 0;

            }
        }

        System.out.print("max sum subarays=" + maxsum);

        sc.close();
    }
}
