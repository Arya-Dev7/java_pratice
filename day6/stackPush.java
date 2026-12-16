package day6;

import java.util.Arrays;
public class stackPush 
{
    static int[] stack=new int[100];
    static int counter=0;
    static void push(int value) {
        stack[counter]=value;
        counter++;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(stack));
        push(10);
        System.out.println(Arrays.toString(stack));
        push(20);
        System.out.println(Arrays.toString(stack));
        push(30);
        System.out.println(Arrays.toString(stack));
        push(40);
        System.out.println(Arrays.toString(stack));
    }
}
