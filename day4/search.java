package day4;
import java.util.*;
public class search
{
    public static void main(String[] args)
    {
        int target =3;
        ArrayList<Integer> s=new ArrayList<>();
        s.addAll(Arrays.asList(1,2,3,3,4,5,6));
        System.out.println(s.indexOf(target));
        System.out.println(s.lastIndexOf(target));
    }
    
}
