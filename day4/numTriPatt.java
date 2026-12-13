package day4;
import java.util.*;

public class numTriPatt 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no of rows: ");
        int n = sc.nextInt();
        for (int i = n; i > 0; i--)
        {
            for (int j = i; j > 0; j--)
            {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
