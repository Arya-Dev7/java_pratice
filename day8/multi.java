package day8;
import java.util.Scanner;
public class multi 
{
    static int a=1;
    static void multip(int n,int x)
    {
        if(a<=x)
        {
            System.out.println(n+"x"+a+"="+(n*a));
            a++;
            multip(n,x);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a num : ");
        int num=sc.nextInt();
        int nums=sc.nextInt();
        multip(num, nums);
        sc.close();
    }
}
