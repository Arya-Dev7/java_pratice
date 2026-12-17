package day8;
import java.util.*;
public class revOdd
{
static void oddno(int n)
{
    if(n>=1)
    {
        if(n%2!=0)
        {
            System.out.print(n + " ");
        }
        oddno(n-1);
    }
}
public static void main(String[] args) 
{
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the no : ");
    int num = sc.nextInt();
    oddno(num);
    sc.close();
}
}
