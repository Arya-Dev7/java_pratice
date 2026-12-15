package day5;

public class main {

    static class node {
        int val;
        node next;

        node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        node head = build(10, 20, 30);
        display(head);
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