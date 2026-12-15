package day6;

public class iteration 
{
    static class node {
        int val;
        node next;

        node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        node head = build(1,2,3,4,5,6,7,8,9,10);
        node slow=head;
        node fast=head;
        int count=0;
        display(head);
        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
            System.out.println("middle element in the iteration "+(++count)+" is "+slow.val);
        }
    }

    static node build(int... values) {
        node head = null;
        node tail = null;

        for (int value : values) {
            node nod = new node(value);

            if (head == null) {
                head = nod;
            } else {
                tail.next = nod;
            }

            tail = nod;
        }

        return head;
    }

    static void display(node head) {
        node current = head;

        while (current != null) {
            System.out.print(current.val);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }

        System.out.println();
    }
    
}
