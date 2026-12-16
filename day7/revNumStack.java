package day7;
import java.util.*;
public class revNumStack
{
    public static void main(String[] args)
    {
        int[] n = {1, 2, 3, 4, 5};
        Deque<Integer> stack = new ArrayDeque<>();

        for (int nums : n)
        {
            stack.push(nums);
        }

        StringBuilder s = new StringBuilder();
        while (!stack.isEmpty())
        {
            s.append(stack.pop());
            if (!stack.isEmpty())
            {
                s.append(" ");
            }
        }
        System.out.println(s.toString());
    }
}
