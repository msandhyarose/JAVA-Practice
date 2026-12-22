package ProblemSET2;
import java.util.Scanner;
public class userNamePrint {

    public static void main(String[] args) 
    {
        /*Scanner sc = new Scanner(System.in);
        System.out.println("Enter first your name");
        String fname = sc.nextLine();
        System.out.println("Enter your last name");
        String lname = sc.nextLine();
        System.out.println("Number of times to print name");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println(fname + " " + lname);
        }
        sc.close();*/

        /*int n = 5;
        int num = 1;
        for (int i = 1; i <=n; i ++)
        {
            for (int j = 1; j <= n; j++)
            {
                System.out.print(num);
                num ++;
            }
            System.out.println();
        }
        
        int n = 2;
        for (int i = 1; i <= n; i++) {
           
            for (int k = 5; k >= i; k--) {
                System.out.print(" ");
            }

            for (int j = 1; j <= (2*i-1); j++) {
                System.out.print("*" ); 
            }
            System.out.println();
            
        }

        for (int i = n; i >= 1; i--) {
           
            for (int k = 5; k >= i; k--) {
                System.out.print(" ");
            }

            for (int j = 1; j <= (2*i-1); j++) {
                System.out.print("*" ); 
            }
            System.out.println();
            
        }*/
    
    



       /*  int n = 5;
    for (int i = 1; i <= n; i++) {
           

        for (int j = 1; j <= i; j++) {
            System.out.print(i); 
        }

        for (int k = i; k < n; k++) {
            System.out.print( (k +1)); 
        }
                System.out.println();

    }*/
               Scanner sc = new Scanner(System.in);

int n = sc.nextInt();
                for(int i = 1; i <=n; i ++)
            {
                for (int j = n; j >=i ; j--)
                    {
                        System.out.print(j + " ");
                    }
                System.out.println();
            }

            int x = sc.nextInt();
                for (int i = 1; i <= x; i++) {
                    
                    for (int k = 1; k <= x - i; k++) {
                        System.out.print(" ");
                    }

                    for (int j = 1; j <= i; j++) {
                        System.out.print("*");
                    }
                    System.out.println();
                }

                sc.close();
    }



}
