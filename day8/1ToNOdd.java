package day8;

import java.util.Scanner;

class ToNOdd
{
    static void printOddNumbers(int a,int n)
    {
        if (a>n)
        {
            return;
        }

        if (a%2!=0)
        {
            System.out.print(a+" ");
        }

        printOddNumbers(a+1,n);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a no: ");
        int num = sc.nextInt();
        printOddNumbers(1, num);
        sc.close();
    }
}
