package day4;
import java.util.Scanner;
public class money 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount : ");
        int a = sc.nextInt();
        System.out.println("2000 notes----->"+a/2000);a%=2000;
        System.out.println("500 notes----->"+a/500);a%=500;
        System.out.println("200 notes----->"+a/200);a%=200;
        System.out.println("100 notes----->"+a/100);a%=100;
        System.out.println("50 notes----->"+a/50);a%=50;
        System.out.println("20 notes/coins----->"+a/20);a%=20;
        System.out.println("10 notes/coins----->"+a/10);a%=10;
        System.out.println("5 notes/coins----->"+a/5);a%=5;
        System.out.println("2 notes/coins----->"+a/2);a%=2;
        System.out.println("1 notes/coins----->"+a/1);a%=1;
        sc.close();
    }
    
}
