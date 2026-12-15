package day6;

public class LListSum 
{
   static class node
   {
    int val;
        node next;

        node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        node head = build(10,20,30,40,50);
        node cur=head;
        int sum=0;
        while(cur!=null)
        {
            sum+=cur.val;
            cur=cur.next;
        }

        display(head);
        System.out.println("sum of the elements : "+sum);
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
