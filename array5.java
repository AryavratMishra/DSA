import java.util.Scanner;

public class array5 {

    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        int sum = 0;
        int max = arr[0];

        // Take input from user

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        int[] pre = new int[n];
        for (int i = 0; i < n; i++) {
            sum = sum + arr[i];
            pre[i] = sum;
        }
        sum = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (i == 0) {
                    sum = pre[j];
                    if (sum > max)
                        max = sum;
                } else {
                    sum = pre[j] - pre[i - 1];
                    if (sum > max)
                        max = sum;
                }

                sum = 0;
            }

        }

        System.out.print("max sum subarays=" + max);

        sc.close();
    }
}
