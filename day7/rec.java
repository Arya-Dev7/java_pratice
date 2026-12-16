package day7;

public class rec
{
    static int count = 1;

    static void method(int n)
    {
        System.out.println(count);
        count++;

        if (count > n)
        {
            return ;
        }
       method(n);
    }

    public static void main(String[] args)
    {
        method(10);
    }
}
