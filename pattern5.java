import java.util.*;

public class pattern5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("enter no of rows: ");
        int n = sc.nextInt();
        int z = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(z + " ");
                z++;
            }
            System.out.println();
        }
        sc.close();
    }

}
