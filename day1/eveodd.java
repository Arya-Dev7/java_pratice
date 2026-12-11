package day1;

public class eveodd 
{
    public static void main(String[] args)
    {
        int[] num={-1,-9,0,-5,2};
        int even=0,odd=0;

        for(int i = 0;i<num.length;i++)
        {
            if (num[i]%2==0)
            {
                even++;
            }
            else
            {
                odd++;
            }
        }

        System.out.println("count of even no : "+even);
        System.out.println("count of odd no : "+odd);
    }
}