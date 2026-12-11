import java.util.*;

public class vector 
{
    public static void main(String[] args) 
    {
       Vector<Integer> a = new Vector<>();
       a.add(10);
       a.add(20);
       a.add(30);
       a.add(0,40);
       System.out.println(a);
       a.addAll(Arrays.asList(50,60,60));
       System.out.println(a);
       a.removeAll(a);
       System.out.println(a);         
}
    
}
