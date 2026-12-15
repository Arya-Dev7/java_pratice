package day5;
public class initial 
{
    String name;
    int age;
    String branch;
public static void main(String[] args)
{
    initial s1=new initial();
    s1.name="zzz";
    s1.age=20;
    s1.branch="ECE";
    System.out.println(" Name:"+s1.name);
    System.out.println(" age:"+s1.age);
    System.out.println(" Branch:"+s1.branch);
    initial s2=new initial();
    System.out.println(" Name:"+s2.name);
    System.out.println(" age:"+s2.age);
    System.out.println(" Branch:"+s2.branch);
}
}