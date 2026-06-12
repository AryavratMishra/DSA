import java.util.Scanner;

public class pattern11 {
    
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner sc = new Scanner(System.in);
        
        // Take input from user
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        
        // code here
        for(int i = 1 ; i <=n ; i++)
        {
                for(int j=1 ; j<=n-i ; j++ ){
                System.out.print(" ");
            }
            
        for(int j=i ; j>=1 ; j-- ){
            
                System.out.print(j);
            }
            for(int j=2 ; j<=i ; j++ ){
            
                System.out.print(j);
            }
            
        
             System.out.println();
        }

      // Close the scanner
        sc.close();
    }
}
