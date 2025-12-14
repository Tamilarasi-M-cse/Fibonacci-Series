import java.util.*;
import java.util.Scanner;

public class FibonacciSeries {

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter No of Terms:");
        int n = sc.nextInt();
        int term1 = 0;
        int term2 = 1;
        System.out.println("Fibonacci Series " + n + " terms;" );
        for(int i = 1;i <= n; i++)
        {
            System.out.print(term1+",");
            int nextTerm = term1 + term2;
             term1 = term2;
             term2= nextTerm;
        }
    }
}