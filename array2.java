import java.util.Scanner;

public class array2 {

    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int totalsubarrsy = 0;

        // Take input from user

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.print("Subarrays ");

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                System.out.print("(");
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k]);
                    if (i == j && j == k)
                        System.out.print("");
                    else
                        System.out.print(",");
                }
                totalsubarrsy++;
                System.out.print(")");
            }
        }

        System.out.println("total subarays=" + totalsubarrsy);

        sc.close();
    }
}
