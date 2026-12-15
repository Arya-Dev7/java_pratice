package day5;

public class LinkedList 
{
    static class node {
        int data;
        node next;

        node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        node n1=new node(10);
        node n2=new node(20);
        node n3=new node(30);
        node n4=new node(40);
        n1.next=n2;
        n2.next=n3;
        n3.next=n4;
        System.out.println(n1.data+"-->"+n2.data+"-->"+n3.data+"-->"+n4.data);
    }
    
}
