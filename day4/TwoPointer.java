package day4;
public class TwoPointer 
{
    public static void main(String[] args) 
    {
        String s = "hello";
        String res ="";
        for(int i=s.length()-1;i>=0;i--)
        {
            res=res+s.charAt(i);
        }
        System.out.println(res);
    }
   

}
