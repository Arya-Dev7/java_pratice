package day4;
public class stringbuilder 
{
    public static void main(String[] args) {
    {
        StringBuilder s = new StringBuilder("hell answers to me");
        StringBuffer s1= new StringBuffer("Answer VICTOR");
        StringBuffer s2= new StringBuffer("how you doing");
        System.out.println(s);
        System.out.println(s1);
        System.out.println(s2);
        s.append(" for I..AM...DOOM");
        System.out.println(s);
        s1.insert(6," me ");
        System.out.println(s1);
        System.out.println(s1.reverse());
        System.out.println(s.delete(0,5));
        System.out.println(s2.length());
        System.out.println(s2.replace(8,13,"doin"));
        //char at
        

    }
}
}
