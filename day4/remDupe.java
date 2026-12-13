package day4;
import java.util.*;
public class remDupe 
{
    public static void main(String[] args)
    {
        LinkedList<Integer> a=new LinkedList<>();
        a.addAll(Arrays.asList(1,1,2,2,3,3,3,4,5,5,6,6));
        HashSet<Integer> b=new HashSet<>(a);
        System.out.println(b);

    }
    
}
