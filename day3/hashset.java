import java.util.*;
public class hashset 
{
    public static void main(String[] args) 
    {
        HashSet<Integer> a = new HashSet<>();
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(40);
        a.add(70);
        HashSet<Integer> b = new HashSet<>();
        b.add(40);
        b.add(50);
        b.add(60);
        b.add(10);
        System.out.println(a);
        System.out.println(b);
        a.addAll(b);
        System.out.println(a);
        a.add(null);
        b.add(null);
        System.out.println(a);
        System.out.println(b);
        b.addAll(a);
        System.out.println(b);
    }
}
