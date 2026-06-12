import java.util.*;

public class pattern7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("enter no of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= 2 * n - 1; j++) {

                if(i==1 ||i==n)
                {
                    if(j<=n-i || j>2*n-i)
                    System.out.print(" ");
                    else
                        System.out.print("*");
                }
                else {
                    
                    if(j==n-i+1 || j== 2*n-i-1)
                        System.out.print("*");
                    else
                        System.out.print(" ");
                    }

                }

               System.out.println();
            }
            
            sc.close();
        }
        
      
    }

