package day4;

import java.util.Scanner;

public class moneyRev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] n = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        int total = 0;

        for (int i = 0; i < n.length; i++) {
            System.out.println("no of " + n[i]);
            int count = sc.nextInt();
            total = total + (count * n[i]);
        }

        sc.close();
        System.out.println("total amount = " + total);
    }
}
