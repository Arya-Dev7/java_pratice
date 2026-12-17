package day8;
public class lin {
    static int linear(int[] a,int ind,int target) 
    {
        if (ind>= a.length) {
            return -1;
        }
        if (a[ind]==target) {
            return ind;
        }
        return linear(a,ind+1,target);
    }

    public static void main(String[] args) 
    {
        int[] a={2, 3, 5, 4, 8, 3};
        int target=4;
        int index=linear(a, 0, target);
        if (index>=0) 
        {
            System.out.println("found element at " +index +" index");
        } else 
        {
            System.out.println("element not found");
        }
    }
}
