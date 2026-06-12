import java.util.Scanner;

public class array1 {

    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        // Take input from user

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.print("pairs ");

        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                
                    System.out.print("(" + arr[i] + ", " + arr[j] + ")");
                
            }
        }

        sc.close();
    }
}
