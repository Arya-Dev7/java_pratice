import java.util.*;

class Main
{
    public static void main(String args[])
    {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(0,5);
        a.removeAll(a);
        //a.remove(Integer.valueOf(10));
        //a.retainAll(Arrays.asList(20,30));
        a.addAll(Arrays.asList(40,50));        
        System.out.println(a.add(30));
        System.out.println(a);
        
    }
}