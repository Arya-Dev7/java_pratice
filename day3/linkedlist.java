import java.util.*;

public class linkedlist
{
    public static void main(String[] args) 
    {
      LinkedList<Integer> a = new LinkedList<>();  
      a.add(10);
      a.add(20);
      a.add(0,5);
      System.out.println(a.add(30));
      System.out.println(a.set(0,20));
      System.out.println(a);
     // System.out.println(a.get(1)); 
     a.addFirst(6);
     System.out.println(a);
     a.addLast(7);
     System.out.println(a);
     a.removeAll(a);
     System.out.println(a);
    } 
}
