package day6;

public class evenoddMaxMinsum 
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
        node head = build(1,9,84,169,5,67,24);
        node cur=head;
        int sum=0;
        int odd=0;
        int even=0;
        int max=0;
        int min=cur.val;
        while(cur!=null)
        {

            if(cur.val%2==0)
            {
                even+=cur.val;
            }
            else{
                odd+=cur.val;
            }
            if(max<cur.val)
            {
                max=cur.val;
            }
            if(min>cur.val)
            {
                min=cur.val;
            }
            sum+=cur.val;
            cur=cur.next;
        }

        display(head);
        System.out.println("The sum of the elements : "+sum);
        System.out.println("sum of odd : "+odd);
        System.out.println("sum of even : "+even);
        System.out.println("max val : "+max);
        System.out.println("min val : "+min);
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
