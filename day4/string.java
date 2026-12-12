package day4;
import java.util.*;
public class string 
{
    public static void main(String[] args)
    {
        String s1=new String("java");
        StringBuffer s2=new StringBuffer("python");
        StringBuilder s3=new StringBuilder("cpp");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        s1= s1.concat(" program");
        System.out.println(s1);
        String s4 = String.join(" -> ","red","blue","green");
        System.out.println(s4);
        //number conversion
        int num =123;
        String s5=String.valueOf(num);
        System.out.println(s5);
        //repeat string
        String s6 = " how you doinnn ";
        System.out.println(s6.repeat(3));
        //to character array
        char[] s7=s6.toCharArray();
        System.out.println(s7);
        //split
        String s8 = "hello brudaa  gud mrrng how you doinn";
        String [] res = s8.split(" ");
        char[] out = s8.toCharArray();
        System.out.println(Arrays.toString(res));
        System.out.println(Arrays.toString(out));
        //replace 
        String s9 = "a1b2c3";
        System.out.println(s9.replaceAll("[0-9]"," "));
        System.out.println(s9.replaceAll("[a-z]",""));
        String s10 = "lollypop";
        //strip and trim
        System.out.println(s10.replaceAll("l","p"));
        String s11 = "Unagi";
        System.out.println(s11.strip());
        System.out.println(s11.trim());
        //buitin methods
        String s12 = "internet";
        System.out.println(s12.length());
        System.out.println(s12.charAt(3));
        System.out.println(s12.substring(4));
        System.out.println(s12.substring(3, 8));
        System.out.println(s12.equals(s11));
        System.out.println(s12.compareTo(s11));
        System.out.println(s12.equalsIgnoreCase(s11));
        System.out.println(s11.toUpperCase());
        System.out.println(s11.toLowerCase());

    }
    
}
