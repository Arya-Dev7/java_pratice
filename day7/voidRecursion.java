package day7;

public class voidRecursion 
{
    static int count=0;
    static void printnum(int n)
    {
        if(n>0)
        {
            count++;
            System.out.println(n);
            printnum(n-1);
        }
    }
    public static void main(String[] args) 
    {
        voidRecursion.printnum(10);
    }
}
