package day4;
public class ascii 
{
    public static void main(String[] args)
    {
        for(int i=0;i<26;i++)
        {
            System.out.print((char)(i+97)+" ");
        }
        for(int i=25;i>=0;i--)
        {
            System.out.println((char)(i+97)+" ");
        }
        for(int i=0;i<26;i++)
        {
            System.out.print((char)(i+65)+" ");
        }
        for(int i=25;i>=0;i--)
        {
            System.out.println((char)(i+65)+" ");
        }
    }
}
