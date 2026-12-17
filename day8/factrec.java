package day8;
import java.util.Scanner;
public class factrec
{
    static int product=1;
    static int factorial(int n)
    {
        if (n >= 1)
        {
            product=product*n;
            factorial(n-1);
        }
        return product;
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no: ");
        int num = sc.nextInt();
        System.out.println("Factorial: " + factorial(num));
        sc.close();
    }
}
