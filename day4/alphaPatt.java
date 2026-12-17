package day4;

import java.util.*;

public class alphaPatt 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter no of row : ");
        int n = sc.nextInt();
        for(int i=0;i<=n;i++)
        {
            for(int j=0;j<=n;j++)
            {
                System.out.print((char)(i+65)+" ");
            }
            System.out.println();
            sc.close();
        }
    }
}
