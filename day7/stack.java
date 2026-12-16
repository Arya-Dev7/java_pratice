//Implementation of stack using linkedlist
package day7;
public class stack 
{
    static class node 
    {
        int data;
        node next;
        node(int data)
        {
            this.data = data;
        }
    }
    static node top = null;
    static int count = 0;
    static void push(int x) 
    {
        node n = new node(x);
        n.next = top;
        top = n;
        count++;
    }
    static void pop() 
    {
        if (top == null) 
        {
            System.out.println("Empty stack");
            return;
        }
        System.out.println("popped " + top.data);
        top = top.next;
        count--;
    }
    static void peek() {
        if (top == null) {
            System.out.println("stack empty");
        } else {
            System.out.println("top: " + top.data);
        }
    }
    static boolean isEmpty() 
    {
        return top == null;
    }
    static int size() 
    {
        return count;
    }
    static void display() 
    {
        node temp = top;
        while (temp != null) 
        {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    public static void main(String[] args) 
    {
        push(10);
        push(20);
        push(30);
        display();
        peek();
        pop();
        peek();
        System.out.println("size: " + size());
    }
}
    

